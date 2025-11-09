package com.example.employeemgmt.config;

import com.example.employeemgmt.model.User;
import com.example.employeemgmt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User(
                        "admin",
                        passwordEncoder.encode("1234"), // encoded password
                        Set.of("ADMIN")
                );
                userRepository.save(admin);
                System.out.println("✅ Default admin user created: username=admin, password=1234");
            }
        };
    }
}
