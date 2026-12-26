
package com.sujal.jobridge.config;

import com.sujal.jobridge.entity.Role;
import com.sujal.jobridge.entity.User;
import com.sujal.jobridge.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataLoader {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String email = "admin@test.com";

            if (userRepository.findByEmail(email).isEmpty()) {

                User admin = new User(
                        "System Admin",
                        email,
                        passwordEncoder.encode("Admin@123"),
                        Role.ADMIN
                );

                userRepository.save(admin);

                System.out.println("Admin account created successfully!");
            }
        };
    }
}
