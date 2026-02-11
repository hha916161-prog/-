package org.example.bishe.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("汽车美容")
                        .description("项目接口文档")
                        .version("1.0.0")
                        .contact(new Contact()  // 修复：直接实例化Contact对象
                                .name("项目组")
                                .url("https://www.admin_token.com")));
    }
}
