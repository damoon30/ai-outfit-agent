package com.outfit.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 衣柜单品实体
 */
@Data
@TableName("wardrobe_item")
public class WardrobeItem {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long userId;
    private String category;
    private String subCategory;
    private String color;
    private String brand;
    private String season;
    private String styleTags;
    private String imageUrl;
    private Integer isAvailable;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @TableLogic
    private Integer deleted;
}
