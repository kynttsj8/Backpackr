package com.backpackr.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI backpackrOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Backpackr API Documentation")
                        .description("Tài liệu API chính thức cho hệ thống Backpackr. Code bởi Tech Lead Kỳ.")
                        .version("v1.0.0"));
    }
}