package com.basespringboot.business;

public interface AuthService {

    /**
     * Vérifie les identifiants et renvoie un jeton JWT signé.
     *
     * @throws com.basespringboot.exception.UnauthorizedException si les identifiants sont invalides
     */
    String login(String username, String password);
}
