package com.outfit.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 穿搭推荐结果实体
 */
@Data
@TableName("outfit_recommendation")
public class OutfitRecommendation {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long requestId;
    private Long userId;
    private String theme;
    private String scene;
    private String topItem;
    private String bottomItem;
    private String outerItem;
    private String shoesItem;
    private String accessories;
    private String reasoning;
    private String shareCopy;
    private String recommendedProducts;
    private BigDecimal totalPrice;
    private Integer isFavorite;
    private Integer feedbackScore;
    private LocalDateTime createdAt;
}
