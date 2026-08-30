package com.technova.eshop.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình Swagger UI / OpenAPI 3.0 với Bearer JWT Authentication.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI technovaOpenAPI() {
        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()
                .info(new Info()
                        .title("TechNova Smart E-Shop - RESTful Web Service API")
                        .description("Tài liệu đặc tả toàn bộ API hệ thống bán lẻ thiết bị điện tử TechNova. " +
                                "Hỗ trợ xác thực Stateless JWT, phân quyền đa cấp RBAC (CUSTOMER, STAFF, MANAGER), " +
                                "và tối ưu hóa truy vấn JPA chống N+1 Query.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TechNova Engineering Team")
                                .email("support@technova.vn")
                                .url("https://technova.vn"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://spring.io/")))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Nhập Bearer JWT Token vào đây (ví dụ: 'eyJhbGciOiJIUzI1NiIsInR5c...')")));
    }
}
