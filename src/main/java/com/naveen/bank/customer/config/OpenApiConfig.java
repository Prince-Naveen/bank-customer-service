package com.naveen.bank.customer.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customerServiceOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Customer Service API")
                        .version("1.0")
                        .description("Commercial Banking & SME Credit Platform - Customer Service")
                        .contact(new Contact()
                                .name("Naveen")
                                .email("naveen@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("API Documentation"));

    }

}