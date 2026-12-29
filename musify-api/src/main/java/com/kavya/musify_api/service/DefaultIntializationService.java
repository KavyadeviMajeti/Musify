
package com.kavya.musify_api.service;

import com.kavya.musify_api.document.User;
import com.kavya.musify_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DefaultIntializationService implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${ADMIN_EMAIL:}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        createDefaultUser();
    }

    private void createDefaultUser() {

        if (adminEmail.isBlank() || adminPassword.isBlank()) {
            log.warn("Admin account creation skipped: credentials not configured.");
            return;
        }

        if (!userRepository.existsByEmail(adminEmail)) {

            User adminUser = User.builder()
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .role(User.Role.ADMIN)
                    .build();

            userRepository.save(adminUser);

            log.info("Default admin user created successfully.");
        } else {
            log.info("Admin user already exists.");
        }
    }
}
