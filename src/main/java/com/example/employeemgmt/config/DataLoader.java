package com.example.employeemgmt.config;

import com.example.employeemgmt.model.User;
import com.example.employeemgmt.model.Employee;
import com.example.employeemgmt.repository.UserRepository;
import com.example.employeemgmt.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(UserRepository userRepository, EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                var admin = new User("admin", passwordEncoder.encode("adminpass"), Set.of("ADMIN","USER"));
                userRepository.save(admin);
            }
            if (userRepository.findByUsername("user").isEmpty()) {
                var user = new User("user", passwordEncoder.encode("userpass"), Set.of("USER"));
                userRepository.save(user);
            }

            if (employeeRepository.count() == 0) {
                employeeRepository.save(new Employee("Alice","Johnson","alice@example.com","Developer"));
                employeeRepository.save(new Employee("Bob","Smith","bob@example.com","Manager"));
            }
        };
    }
}
