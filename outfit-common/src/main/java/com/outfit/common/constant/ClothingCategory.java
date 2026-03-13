package com.outfit.common.constant;

/**
 * 服装品类枚举
 */
public enum ClothingCategory {
    TOP("上装"),
    BOTTOM("下装"),
    OUTER("外套"),
    SHOES("鞋子"),
    ACCESSORY("配饰");

    private final String label;

    ClothingCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
