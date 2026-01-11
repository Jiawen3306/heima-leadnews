package com.heima.common.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
* 设置整个 API 文档的 全局信息
* */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("黑马头条API文档")
                        .version("1.0.0")
                        .description("黑马头条平台管理API文档")
                        .contact(new Contact()
                                .name("黑马程序员")
                                .email("")));
    }
}
