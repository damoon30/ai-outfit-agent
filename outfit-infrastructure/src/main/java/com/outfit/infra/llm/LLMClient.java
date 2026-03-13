package com.outfit.infra.llm;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.outfit.api.vo.WardrobeItemVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * LLM 客户端 (支持 Mock 模式)
 */
@Slf4j
@Component
public class LLMClient {
    
    @Value("${llm.mode:mock}")
    private String mode;
    
    /**
     * 生成穿搭推荐 (Mock 实现)
     */
    public String generateOutfit(String userInput, String scene, String weather, List<WardrobeItemVO> wardrobe) {
        if ("mock".equals(mode)) {
            return generateMockOutfit(userInput, scene, weather, wardrobe);
        }
        // TODO: 实现真实 LLM 调用
        return generateMockOutfit(userInput, scene, weather, wardrobe);
    }
    
    private String generateMockOutfit(String userInput, String scene, String weather, List<WardrobeItemVO> wardrobe) {
        // 简单的 Mock 数据生成
        JSONObject result = new JSONObject();
        result.put("theme", "商务休闲风格");
        result.put("scene", scene != null ? scene : "COMMUTE");
        
        // 根据衣柜匹配
        boolean hasWhiteTshirt = wardrobe.stream().anyMatch(i -> 
            "TOP".equals(i.getCategory()) && "白色".equals(i.getColor()));
        boolean hasJeans = wardrobe.stream().anyMatch(i -> 
            "BOTTOM".equals(i.getCategory()) && i.getSubCategory() != null && i.getSubCategory().contains("JEANS"));
        
        // 上装
        JSONObject top = new JSONObject();
        if (hasWhiteTshirt) {
            top.put("type", "WARDROBE");
            top.put("name", "白色基础T恤");
            top.put("category", "TOP");
            top.put("color", "白色");
        } else {
            top.put("type", "PRODUCT");
            top.put("name", "商务衬衫");
            top.put("category", "TOP");
            top.put("color", "蓝色");
        }
        result.put("top", top);
        
        // 下装
        JSONObject bottom = new JSONObject();
        if (hasJeans) {
            bottom.put("type", "WARDROBE");
            bottom.put("name", "修身牛仔裤");
            bottom.put("category", "BOTTOM");
            bottom.put("color", "深蓝");
        } else {
            bottom.put("type", "PRODUCT");
            bottom.put("name", "休闲西裤");
            bottom.put("category", "BOTTOM");
            bottom.put("color", "黑色");
        }
        result.put("bottom", bottom);
        
        // 外套
        JSONObject outer = new JSONObject();
        outer.put("type", "PRODUCT");
        outer.put("name", "飞行员夹克");
        outer.put("category", "OUTER");
        outer.put("color", "黑色");
        result.put("outer", outer);
        
        // 鞋子
        JSONObject shoes = new JSONObject();
        shoes.put("type", "WARDROBE");
        shoes.put("name", "白色运动鞋");
        shoes.put("category", "SHOES");
        shoes.put("color", "白色");
        result.put("shoes", shoes);
        
        // 配饰
        JSONArray accessories = new JSONArray();
        JSONObject bag = new JSONObject();
        bag.put("type", "PRODUCT");
        bag.put("name", "单肩包");
        bag.put("category", "ACCESSORY");
        bag.put("color", "棕色");
        accessories.add(bag);
        result.put("accessories", accessories);
        
        result.put("reasoning", "根据您的需求，推荐商务休闲风格。" +
            "白色T恤搭配牛仔裤，清爽舒适；" +
            "外搭飞行员夹克增加层次感；" +
            "白色运动鞋既休闲又舒适。");
        result.put("shareCopy", "今日穿搭：商务休闲风✨ 简单舒适又得体，适合日常通勤～");
        
        return result.toJSONString();
    }
}
