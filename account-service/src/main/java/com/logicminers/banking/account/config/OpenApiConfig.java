package com.logicminers.banking.account.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI accountServiceOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Enterprise Banking - Account Service API")
                        .description("REST APIs for managing bank accounts.")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("LogicMiners")
                                .email("support@logicminers.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Enterprise Banking Documentation"));

    }

}