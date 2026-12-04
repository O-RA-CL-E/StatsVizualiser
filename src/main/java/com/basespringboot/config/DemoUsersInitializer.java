package com.basespringboot.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.basespringboot.form.Role;
import com.basespringboot.form.User;
import com.basespringboot.repository.UserRepository;

import lombok.RequiredArgsConstructor;

/**
 * Crée 2 utilisateurs fictifs au démarrage de l'application.
 * Ne fait rien s'ils existent déjà (l'app peut redémarrer sans doublon).
 * Identifiants fictifs, uniquement pour la démo.
 */
@Component
@RequiredArgsConstructor
public class DemoUsersInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createIfMissing("alice", "alice123");
        createIfMissing("bob", "bob123");
    }

    private void createIfMissing(String username, String rawPassword) {
        if (userRepository.existsByUsername(username)) {
            return;
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(Role.USER);
        userRepository.save(user);
    }
}
