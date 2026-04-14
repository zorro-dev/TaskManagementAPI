package com.zorro.taskmanagement.config;

import com.zorro.taskmanagement.entity.AppUser;
import com.zorro.taskmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.enabled:false}")
    private boolean adminEnabled;

    @Value("${app.admin.full-name:Admin User}")
    private String adminFullName;

    @Value("${app.admin.email:admin@example.com}")
    private String adminEmail;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:admin123}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (!adminEnabled || userRepository.existsByUsername(adminUsername)) {
            return;
        }

        AppUser admin = AppUser.builder()
                .fullName(adminFullName)
                .email(adminEmail)
                .username(adminUsername)
                .password(passwordEncoder.encode(adminPassword))
                .role(AppUser.Role.ADMIN)
                .build();

        userRepository.save(admin);
    }
}
