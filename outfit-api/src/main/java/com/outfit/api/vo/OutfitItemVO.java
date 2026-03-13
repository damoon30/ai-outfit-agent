package com.outfit.api.vo;

import lombok.Data;

/**
 * 穿搭单品项 VO
 */
@Data
public class OutfitItemVO {
    private String type;
    private Long wardrobeItemId;
    private Long productId;
    private String name;
    private String category;
    private String color;
    private String imageUrl;
}
