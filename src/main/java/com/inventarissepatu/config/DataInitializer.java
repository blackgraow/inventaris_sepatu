package com.inventarissepatu.config;

import com.inventarissepatu.entity.User;
import com.inventarissepatu.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        final String defaultUsername = "admin";
        final String defaultPassword = "admin123";

        User admin = userRepository.findByUsername(defaultUsername).orElseGet(User::new);

        if (admin.getId() == null) {
            admin.setUsername(defaultUsername);
            admin.setRole("ADMIN");
        }

        if (admin.getId() == null || !passwordEncoder.matches(defaultPassword, admin.getPassword())) {
            admin.setPassword(passwordEncoder.encode(defaultPassword));
            userRepository.save(admin);
        }
    }
}
