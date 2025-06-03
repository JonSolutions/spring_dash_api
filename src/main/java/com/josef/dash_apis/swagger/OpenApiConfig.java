package com.josef.dash_apis.swagger;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Dash APIs - Customer Management System(@josefDeEmpire)")
                        .version("1.0")
                        .description("Customer Management Apis performing CRUD operations such as creating, updating, deleting, and retrieving customers, orders, etc."));
    }
}

