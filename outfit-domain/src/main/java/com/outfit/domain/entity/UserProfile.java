package com.outfit.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户画像实体
 */
@Data
@TableName("user_profile")
public class UserProfile {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long userId;
    private String gender;
    private Integer age;
    private Integer height;
    private Integer weight;
    private String bodyType;
    private String city;
    private String stylePreference;
    private Integer budgetMonthly;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
