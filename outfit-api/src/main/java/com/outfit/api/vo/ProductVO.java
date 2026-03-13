package com.outfit.api.vo;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 商品 VO
 */
@Data
public class ProductVO {
    private Long productId;
    private String name;
    private String category;
    private String color;
    private BigDecimal price;
    private String imageUrl;
    private String purchaseUrl;
}
