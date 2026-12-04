package com.basespringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    private static final String BEARER = "bearerAuth";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de suivi d'audience")
                        .description("Suivi de la croissance d'audience de comptes sur les réseaux sociaux. "
                                + "Obtenir un jeton avec POST /auth/login, puis cliquer sur Authorize.")
                        .version("1.0"))
                // Déclare le type de sécurité : un JWT envoyé en "Authorization: Bearer ..."
                .components(new Components().addSecuritySchemes(BEARER, new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")))
                // Applique ce type de sécurité à tous les endpoints par défaut
                .addSecurityItem(new SecurityRequirement().addList(BEARER));
    }
}