package com.example.demo.config;

import com.example.demo.entity.Role;
import com.example.demo.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.count() == 0) {
                Role userRole = new Role();
                userRole.setRoleName(Role.RoleName.ROLE_USER);  // ⬅️ Use Role.RoleName
                roleRepository.save(userRole);

                Role adminRole = new Role();
                adminRole.setRoleName(Role.RoleName.ROLE_ADMIN);  // ⬅️ Use Role.RoleName
                roleRepository.save(adminRole);

                System.out.println("✅ Default roles created successfully!");
            }
        };
    }
}