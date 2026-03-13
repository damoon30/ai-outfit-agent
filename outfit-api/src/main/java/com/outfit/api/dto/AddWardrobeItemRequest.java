package com.outfit.api.dto;

import lombok.Data;

/**
 * 添加衣柜单品请求
 */
@Data
public class AddWardrobeItemRequest {
    private Long userId;
    private String category;
    private String subCategory;
    private String color;
    private String brand;
    private String season;
    private String styleTags;
    private String imageUrl;
    private String note;
}
