package com.outfit.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 穿搭请求实体
 */
@Data
@TableName("outfit_request")
public class OutfitRequest {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long userId;
    private String rawInput;
    private String scene;
    private String city;
    private String weatherInfo;
    private String constraints;
    private String status;
    private String errorMsg;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}
