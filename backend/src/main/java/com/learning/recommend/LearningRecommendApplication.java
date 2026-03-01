package com.learning.recommend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@MapperScan("com.learning.recommend.mapper")
@EnableAsync
public class LearningRecommendApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearningRecommendApplication.class, args);
    }
}
