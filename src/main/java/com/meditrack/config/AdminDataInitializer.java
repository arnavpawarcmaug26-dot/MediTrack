
package com.meditrack.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;
import com.meditrack.repository.UserRepository;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Create Admin if it doesn't exist
            if (userRepository.findByUsername("admin").isEmpty()) {

                User admin = new User();

                admin.setFullName("MediTrack Admin");
                admin.setUsername("admin");
                admin.setEmail("admin@meditrack.com");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setPhone("9999999999");
                admin.setRole(UserRole.ROLE_ADMIN);

                userRepository.save(admin);

                System.out.println("Initial Admin account created!");
            }

            // Create Staff if it doesn't exist
            if (userRepository.findByUsername("staff").isEmpty()) {

                User staff = new User();

                staff.setFullName("MediTrack Staff");
                staff.setUsername("staff");
                staff.setEmail("staff@meditrack.com");
                staff.setPassword(passwordEncoder.encode("Staff@123"));
                staff.setPhone("8888888888");
                staff.setRole(UserRole.ROLE_STAFF);

                userRepository.save(staff);

                System.out.println("Initial Staff account created!");
            }
        };
    }
}
