package com.outfit.api.dto;

import lombok.Data;

/**
 * 创建用户画像请求
 */
@Data
public class CreateUserProfileRequest {
    private Long userId;
    private String gender;
    private Integer age;
    private Integer height;
    private Integer weight;
    private String bodyType;
    private String city;
    private String stylePreference;
    private Integer budgetMonthly;
}
