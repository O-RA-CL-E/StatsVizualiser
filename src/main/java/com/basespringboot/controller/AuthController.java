package com.basespringboot.controller;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.basespringboot.business.AuthService;

import io.swagger.v3.oas.annotations.security.SecurityRequirements;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@SecurityRequirements
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // POST /auth/login (Form URL Encoded : username, password) -> 200, 401
    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, String> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {
        return Map.of("access_token", authService.login(username, password));
    }
}
