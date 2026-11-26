package com.example.securitydemo.config;

import com.example.securitydemo.repository.RoleRepository;
import com.example.securitydemo.service.UserService;
import com.example.securitydemo.entity.Role;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeRoles(RoleRepository roleRepository) {

        return args -> {

            createRoleIfNotExists(roleRepository, "ROLE_USER");
            createRoleIfNotExists(roleRepository, "ROLE_ADMIN");
            createRoleIfNotExists(roleRepository, "ROLE_MANAGER");

        };
    }


    private void createRoleIfNotExists(RoleRepository roleRepository, String name) {

        if (roleRepository.findByName(name).isEmpty()) {

            Role role = new Role(name);

            roleRepository.save(role);
        }
    }
}