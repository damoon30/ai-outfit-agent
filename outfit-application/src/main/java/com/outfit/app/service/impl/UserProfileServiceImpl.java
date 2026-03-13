package com.outfit.app.service.impl;

import com.outfit.api.dto.CreateUserProfileRequest;
import com.outfit.api.vo.UserProfileVO;
import com.outfit.app.service.UserProfileService;
import com.outfit.domain.entity.UserProfile;
import com.outfit.domain.repository.UserProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {
    
    private final UserProfileMapper userProfileMapper;
    
    @Override
    public UserProfileVO saveProfile(CreateUserProfileRequest request) {
        UserProfile profile = userProfileMapper.selectById(request.getUserId());
        if (profile == null) {
            profile = new UserProfile();
            profile.setUserId(request.getUserId());
        }
        BeanUtils.copyProperties(request, profile);
        userProfileMapper.insertOrUpdate(profile);
        
        UserProfileVO vo = new UserProfileVO();
        BeanUtils.copyProperties(profile, vo);
        return vo;
    }
    
    @Override
    public UserProfileVO getProfile(Long userId) {
        UserProfile profile = userProfileMapper.selectById(userId);
        if (profile == null) {
            return null;
        }
        UserProfileVO vo = new UserProfileVO();
        BeanUtils.copyProperties(profile, vo);
        return vo;
    }
}
