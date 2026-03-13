package com.outfit.app.service;

import com.outfit.api.dto.CreateUserProfileRequest;
import com.outfit.api.vo.UserProfileVO;

/**
 * 用户画像服务
 */
public interface UserProfileService {
    
    /**
     * 创建或更新用户画像
     */
    UserProfileVO saveProfile(CreateUserProfileRequest request);
    
    /**
     * 查询用户画像
     */
    UserProfileVO getProfile(Long userId);
}
