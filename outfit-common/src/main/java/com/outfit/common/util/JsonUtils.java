package com.outfit.common.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;

/**
 * JSON 工具类
 */
public class JsonUtils {
    
    public static String toJson(Object obj) {
        return JSON.toJSONString(obj);
    }
    
    public static <T> T fromJson(String json, Class<T> clazz) {
        return JSON.parseObject(json, clazz);
    }
    
    public static JSONObject parseObject(String json) {
        return JSON.parseObject(json);
    }
}
