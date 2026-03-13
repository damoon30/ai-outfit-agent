package com.outfit.agent.orchestrator;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.outfit.api.dto.OutfitRequestDTO;
import com.outfit.api.vo.*;
import com.outfit.app.service.WardrobeService;
import com.outfit.domain.entity.*;
import com.outfit.domain.repository.*;
import com.outfit.infra.llm.LLMClient;
import com.outfit.infra.weather.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 穿搭 Agent 编排器
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OutfitAgentOrchestrator {
    
    private final OutfitRequestMapper requestMapper;
    private final OutfitRecommendationMapper recommendationMapper;
    private final WardrobeService wardrobeService;
    private final ProductMapper productMapper;
    private final LLMClient llmClient;
    private final WeatherService weatherService;
    
    /**
     * 执行穿搭推荐流程
     */
    @Transactional
    public OutfitRecommendationVO recommend(OutfitRequestDTO requestDTO) {
        // 1. 保存请求
        OutfitRequest request = new OutfitRequest();
        request.setUserId(requestDTO.getUserId());
        request.setRawInput(requestDTO.getRawInput());
        request.setScene(requestDTO.getScene());
        request.setCity(requestDTO.getCity());
        request.setStatus("PROCESSING");
        requestMapper.insert(request);
        
        try {
            // 2. 获取天气信息
            String weatherInfo = weatherService.getWeather(requestDTO.getCity());
            request.setWeatherInfo(weatherInfo);
            
            // 3. 获取用户衣柜
            List<WardrobeItemVO> wardrobeItems = wardrobeService.getItems(requestDTO.getUserId());
            
            // 4. LLM 意图解析 + 穿搭规划 (简化版，直接生成)
            String recommendationJson = llmClient.generateOutfit(
                requestDTO.getRawInput(), 
                requestDTO.getScene(), 
                weatherInfo,
                wardrobeItems
            );
            
            // 5. 解析结果并补齐商品
            OutfitRecommendationVO result = parseAndFillProducts(recommendationJson, requestDTO.getUserId());
            result.setRequestId(request.getId());
            
            // 6. 保存结果
            saveRecommendation(request.getId(), requestDTO.getUserId(), result);
            
            // 7. 更新请求状态
            request.setStatus("COMPLETED");
            request.setCompletedAt(LocalDateTime.now());
            requestMapper.updateById(request);
            
            return result;
            
        } catch (Exception e) {
            log.error("推荐失败", e);
            request.setStatus("FAILED");
            request.setErrorMsg(e.getMessage());
            requestMapper.updateById(request);
            throw new RuntimeException("推荐失败: " + e.getMessage());
        }
    }
    
    /**
     * 解析LLM结果并补齐缺失商品
     */
    private OutfitRecommendationVO parseAndFillProducts(String json, Long userId) {
        JSONObject obj = JSON.parseObject(json);
        OutfitRecommendationVO vo = new OutfitRecommendationVO();
        
        vo.setTheme(obj.getString("theme"));
        vo.setScene(obj.getString("scene"));
        
        // 解析各品类
        vo.setTop(parseItem(obj.getJSONObject("top")));
        vo.setBottom(parseItem(obj.getJSONObject("bottom")));
        vo.setOuter(parseItem(obj.getJSONObject("outer")));
        vo.setShoes(parseItem(obj.getJSONObject("shoes")));
        
        // 配饰
        JSONArray accArray = obj.getJSONArray("accessories");
        if (accArray != null) {
            vo.setAccessories(accArray.stream()
                .map(o -> parseItem((JSONObject) o))
                .collect(Collectors.toList()));
        }
        
        vo.setReasoning(obj.getString("reasoning"));
        vo.setShareCopy(obj.getString("shareCopy"));
        
        // 补齐商品推荐
        List<ProductVO> products = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;
        
        // 为每个缺失品类推荐商品
        String[] categories = {"TOP", "BOTTOM", "OUTER", "SHOES"};
        for (String cat : categories) {
            if (needProductRecommendation(vo, cat)) {
                List<Product> prods = productMapper.selectByCategory(cat, 2);
                for (Product p : prods) {
                    ProductVO pvo = new ProductVO();
                    BeanUtils.copyProperties(p, pvo);
                    pvo.setProductId(p.getId());
                    products.add(pvo);
                    totalPrice = totalPrice.add(p.getPrice());
                }
            }
        }
        
        vo.setRecommendedProducts(products);
        vo.setTotalPrice(totalPrice);
        
        return vo;
    }
    
    private OutfitItemVO parseItem(JSONObject obj) {
        if (obj == null) return null;
        OutfitItemVO vo = new OutfitItemVO();
        vo.setType(obj.getString("type"));
        vo.setName(obj.getString("name"));
        vo.setCategory(obj.getString("category"));
        vo.setColor(obj.getString("color"));
        vo.setImageUrl(obj.getString("imageUrl"));
        return vo;
    }
    
    private boolean needProductRecommendation(OutfitRecommendationVO vo, String category) {
        // 简化逻辑：检查该品类是否有 wardrobe 来源的单品
        OutfitItemVO item = getItemByCategory(vo, category);
        return item == null || !"WARDROBE".equals(item.getType());
    }
    
    private OutfitItemVO getItemByCategory(OutfitRecommendationVO vo, String category) {
        switch (category) {
            case "TOP": return vo.getTop();
            case "BOTTOM": return vo.getBottom();
            case "OUTER": return vo.getOuter();
            case "SHOES": return vo.getShoes();
            default: return null;
        }
    }
    
    private void saveRecommendation(Long requestId, Long userId, OutfitRecommendationVO vo) {
        OutfitRecommendation rec = new OutfitRecommendation();
        rec.setRequestId(requestId);
        rec.setUserId(userId);
        rec.setTheme(vo.getTheme());
        rec.setScene(vo.getScene());
        rec.setTopItem(JSON.toJSONString(vo.getTop()));
        rec.setBottomItem(JSON.toJSONString(vo.getBottom()));
        rec.setOuterItem(JSON.toJSONString(vo.getOuter()));
        rec.setShoesItem(JSON.toJSONString(vo.getShoes()));
        rec.setAccessories(JSON.toJSONString(vo.getAccessories()));
        rec.setReasoning(vo.getReasoning());
        rec.setShareCopy(vo.getShareCopy());
        rec.setRecommendedProducts(JSON.toJSONString(vo.getRecommendedProducts()));
        rec.setTotalPrice(vo.getTotalPrice());
        rec.setIsFavorite(0);
        recommendationMapper.insert(rec);
        
        vo.setRecommendationId(rec.getId());
    }
}
