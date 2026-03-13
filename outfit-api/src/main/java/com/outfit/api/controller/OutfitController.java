package com.outfit.api.controller;

import com.outfit.api.dto.CreateUserProfileRequest;
import com.outfit.api.dto.OutfitRequestDTO;
import com.outfit.api.dto.OutfitFeedbackDTO;
import com.outfit.api.vo.*;
import com.outfit.app.service.UserProfileService;
import com.outfit.app.service.WardrobeService;
import com.outfit.agent.orchestrator.OutfitAgentOrchestrator;
import com.outfit.common.exception.BusinessException;
import com.outfit.domain.entity.OutfitRecommendation;
import com.outfit.domain.repository.OutfitRecommendationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 穿搭 API 控制器
 */
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class OutfitController {
    
    private final UserProfileService userProfileService;
    private final WardrobeService wardrobeService;
    private final OutfitAgentOrchestrator agentOrchestrator;
    private final OutfitRecommendationMapper recommendationMapper;
    
    /**
     * 创建/更新用户画像
     */
    @PostMapping("/user/profile")
    public UserProfileVO createProfile(@RequestBody CreateUserProfileRequest request) {
        return userProfileService.saveProfile(request);
    }
    
    /**
     * 查询用户画像
     */
    @GetMapping("/user/profile/{userId}")
    public UserProfileVO getProfile(@PathVariable Long userId) {
        UserProfileVO profile = userProfileService.getProfile(userId);
        if (profile == null) {
            throw new BusinessException("用户画像不存在");
        }
        return profile;
    }
    
    /**
     * 添加衣柜单品
     */
    @PostMapping("/wardrobe/items")
    public WardrobeItemVO addWardrobeItem(@RequestBody com.outfit.api.dto.AddWardrobeItemRequest request) {
        return wardrobeService.addItem(request);
    }
    
    /**
     * 查询衣柜单品
     */
    @GetMapping("/wardrobe/items/{userId}")
    public List<WardrobeItemVO> getWardrobeItems(@PathVariable Long userId) {
        return wardrobeService.getItems(userId);
    }
    
    /**
     * 创建穿搭请求
     */
    @PostMapping("/outfit/request")
    public OutfitRecommendationVO createOutfitRequest(@RequestBody OutfitRequestDTO request) {
        return agentOrchestrator.recommend(request);
    }
    
    /**
     * 获取今日穿搭 (快速推荐)
     */
    @GetMapping("/outfit/today/{userId}")
    public OutfitRecommendationVO getTodayOutfit(@PathVariable Long userId) {
        OutfitRequestDTO request = new OutfitRequestDTO();
        request.setUserId(userId);
        request.setRawInput("今天上班怎么穿");
        request.setScene("COMMUTE");
        request.setCity("上海");
        return agentOrchestrator.recommend(request);
    }
    
    /**
     * 查询穿搭推荐结果
     */
    @GetMapping("/outfit/recommendation/{requestId}")
    public OutfitRecommendationVO getRecommendation(@PathVariable Long requestId) {
        OutfitRecommendation rec = recommendationMapper.selectById(requestId);
        if (rec == null) {
            throw new BusinessException("推荐记录不存在");
        }
        // TODO: 转换为 VO
        return new OutfitRecommendationVO();
    }
    
    /**
     * 提交用户反馈
     */
    @PostMapping("/outfit/feedback")
    public String submitFeedback(@RequestBody OutfitFeedbackDTO feedback) {
        OutfitRecommendation rec = recommendationMapper.selectById(feedback.getRecommendationId());
        if (rec == null) {
            throw new BusinessException("推荐记录不存在");
        }
        rec.setFeedbackScore(feedback.getScore());
        recommendationMapper.updateById(rec);
        return "反馈提交成功";
    }
}
