package com.outfit.common.util;

import cn.hutool.core.util.IdUtil;

/**
 * ID 生成工具
 */
public class IdUtils {
    
    public static Long nextId() {
        return IdUtil.getSnowflakeNextId();
    }
    
    public static String nextRequestId() {
        return IdUtil.fastSimpleUUID();
    }
}
