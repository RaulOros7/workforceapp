package com.workforceapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI workforceAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Workforce App  API")
                        .description("API pentru gestionearea angajatilor")
                        .version("1.0"));
    }
}
