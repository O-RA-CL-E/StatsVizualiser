package com.basespringboot.exception;

/**
 * Levée quand l'authentification échoue (mauvais identifiants).
 * Traduite en HTTP 401 par GlobalExceptionHandler.
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}
