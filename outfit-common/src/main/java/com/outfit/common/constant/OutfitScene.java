package com.outfit.common.constant;

/**
 * 穿搭场景枚举
 */
public enum OutfitScene {
    COMMUTE("通勤"),
    DATE("约会"),
    BUSINESS_TRIP("出差"),
    TRAVEL("旅行"),
    INTERVIEW("面试"),
    CASUAL("休闲"),
    PARTY("聚会"),
    SPORTS("运动");

    private final String label;

    OutfitScene(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
