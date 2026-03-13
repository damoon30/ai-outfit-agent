package com.outfit.api.dto;

import lombok.Data;

/**
 * 用户反馈 DTO
 */
@Data
public class OutfitFeedbackDTO {
    private Long recommendationId;
    private Integer score;
    private String comment;
}
