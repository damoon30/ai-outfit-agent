package com.outfit.api.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 衣柜单品 VO
 */
@Data
public class WardrobeItemVO {
    private Long id;
    private String category;
    private String subCategory;
    private String color;
    private String brand;
    private String season;
    private String styleTags;
    private String imageUrl;
    private String note;
    private LocalDateTime createdAt;
}
