package com.coderhouse.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title("API Proyecto Coder")
                .version("1.0")
                .description("Documentación de la API del proyecto de compras hecho por Julian Giansanti")
                .contact(new Contact()
						.name("Julian Pablo Giansanti")
						.email("juliangiansanti@gmail.com")
						.url("https://github.com/JulianGiansanti7"))
            );
    }
}