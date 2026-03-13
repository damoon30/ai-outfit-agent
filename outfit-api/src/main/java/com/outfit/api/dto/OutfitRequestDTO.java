package com.outfit.api.dto;

import lombok.Data;

/**
 * 穿搭请求 DTO
 */
@Data
public class OutfitRequestDTO {
    private Long userId;
    private String rawInput;
    private String scene;
    private String city;
}
