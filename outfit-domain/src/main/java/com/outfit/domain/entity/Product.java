package com.outfit.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品池实体
 */
@Data
@TableName("product")
public class Product {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private String category;
    private String subCategory;
    private String name;
    private String color;
    private String styleTags;
    private BigDecimal price;
    private String imageUrl;
    private String purchaseUrl;
    private String source;
    private String season;
    private Integer status;
    private LocalDateTime createdAt;
}
