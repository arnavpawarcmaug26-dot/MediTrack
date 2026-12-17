package com.meditrack.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.meditrack.entities.AccountStatus;
import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;
import com.meditrack.repository.UserRepository;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${MEDITRACK_ADMIN_PASSWORD:}")
            String adminPassword,
            @Value("${MEDITRACK_STAFF_PASSWORD:}")
            String staffPassword) {

        return args -> {

            // Create Admin if it doesn't exist
            if (userRepository.findByUsername("admin").isEmpty()) {

                if (adminPassword.isBlank()) {

                    throw new IllegalStateException(
                            "Set MEDITRACK_ADMIN_PASSWORD before creating "
                            + "the initial admin account.");
                }

                User admin = new User();

                admin.setFullName("MediTrack Admin");
                admin.setUsername("admin");
                admin.setEmail("admin@meditrack.com");

                admin.setPassword(
                        passwordEncoder.encode(adminPassword));

                admin.setPhone("9999999999");

                admin.setRole(UserRole.ROLE_ADMIN);

                // Initial admin must be approved
                admin.setAccountStatus(AccountStatus.APPROVED);

                userRepository.save(admin);

                System.out.println(
                        "Initial Admin account created!");
            }

            // Create optional initial staff account
            if (userRepository.findByUsername("staff").isEmpty()
                    && !staffPassword.isBlank()) {

                User staff = new User();

                staff.setFullName("MediTrack Staff");
                staff.setUsername("staff");
                staff.setEmail("staff@meditrack.com");

                staff.setPassword(
                        passwordEncoder.encode(staffPassword));

                staff.setPhone("8888888888");

                staff.setRole(UserRole.ROLE_STAFF);

                // Trusted initial staff account is approved
                staff.setAccountStatus(AccountStatus.APPROVED);

                userRepository.save(staff);

                System.out.println(
                        "Initial Staff account created!");
            }
        };
    }
}