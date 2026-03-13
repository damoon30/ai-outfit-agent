package com.outfit.api.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

/**
 * 穿搭推荐结果 VO
 */
@Data
public class OutfitRecommendationVO {
    private Long recommendationId;
    private Long requestId;
    private String theme;
    private String scene;
    private OutfitItemVO top;
    private OutfitItemVO bottom;
    private OutfitItemVO outer;
    private OutfitItemVO shoes;
    private List<OutfitItemVO> accessories;
    private String reasoning;
    private String shareCopy;
    private List<ProductVO> recommendedProducts;
    private BigDecimal totalPrice;
}
