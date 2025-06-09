package com.josef.dash_apis.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        String SECURITY_SCHEME_NAME = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("Dash APIs - Customer Management System(@josefDeEmpire)")
                        .version("1.0")
                        .description("Customer Management Apis performing CRUD operations such as creating, updating, deleting, and retrieving customers, orders, etc."))
                .externalDocs(new ExternalDocumentation()
                        .description("Complete API Documentation & Source Code")
                        .url("https://github.com/JonSolutions/SpringSecurityAPI")
                )
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME, new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT Bearer Token Authentication")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME));
    }
}
