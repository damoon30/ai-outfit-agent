package com.outfit.api.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户画像 VO
 */
@Data
public class UserProfileVO {
    private Long userId;
    private String gender;
    private Integer age;
    private Integer height;
    private Integer weight;
    private String bodyType;
    private String city;
    private String stylePreference;
    private Integer budgetMonthly;
    private LocalDateTime updatedAt;
}
