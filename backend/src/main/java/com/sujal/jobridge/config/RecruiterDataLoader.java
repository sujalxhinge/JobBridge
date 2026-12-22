
package com.sujal.jobridge.config;

import com.sujal.jobridge.entity.Role;
import com.sujal.jobridge.entity.User;
import com.sujal.jobridge.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class RecruiterDataLoader {

    @Bean
    public CommandLineRunner createSecondRecruiter(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String email = "recruiter2@test.com";

            if (userRepository.findByEmail(email).isEmpty()) {

                User recruiter = new User(
                        "Second Recruiter",
                        email,
                        passwordEncoder.encode("Recruiter@123"),
                        Role.RECRUITER
                );

                userRepository.save(recruiter);

                System.out.println("Second recruiter created!");
            }
        };
    }
}
