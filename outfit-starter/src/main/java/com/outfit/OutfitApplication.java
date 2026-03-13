package com.outfit;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * AI 穿搭 Agent 系统启动类
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.outfit")
@MapperScan(basePackages = "com.outfit.**.mapper")
public class OutfitApplication {

    public static void main(String[] args) {
        SpringApplication.run(OutfitApplication.class, args);
    }
}
