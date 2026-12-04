package com.basespringboot.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Paramètres JWT lus dans application.yaml (préfixe app.jwt).
 *
 * @param secret            clé secrète HS256 (au moins 32 caractères)
 * @param issuer            valeur de la claim "iss"
 * @param expirationMinutes durée de validité du jeton, en minutes
 */
@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(String secret, String issuer, long expirationMinutes) {
}

