package com.artwork.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI artworkOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Artwork Platform API")
                        .description("在线绘画平台接口文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Artwork Team")));
    }
}
