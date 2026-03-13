package com.outfit.infra.weather;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 天气服务 (支持 Mock 模式)
 */
@Slf4j
@Component
public class WeatherService {
    
    @Value("${weather.mode:mock}")
    private String mode;
    
    /**
     * 获取天气信息
     */
    public String getWeather(String city) {
        if ("mock".equals(mode) || city == null || city.isEmpty()) {
            return getMockWeather(city);
        }
        // TODO: 实现真实天气 API 调用
        return getMockWeather(city);
    }
    
    private String getMockWeather(String city) {
        // Mock 天气数据
        return "{\n" +
            "  \"city\": \"" + (city != null ? city : "上海") + "\",\n" +
            "  \"temperature\": 18,\n" +
            "  \"weather\": \"多云\",\n" +
            "  \"humidity\": 65,\n" +
            "  \"windLevel\": 2\n" +
            "}";
    }
}
