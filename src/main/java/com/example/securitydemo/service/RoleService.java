package com.example.securitydemo.service;

import org.springframework.stereotype.Service;

import com.example.securitydemo.entity.Role;
import com.example.securitydemo.repository.RoleRepository;

import jakarta.transaction.Transactional;

@Service 
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository repository){
        this.roleRepository=repository;
    }


    @Transactional 
    public Role createRole(String name){
        if (roleRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Role Already Exists");
            
        }

        Role role = new Role(name);

        return roleRepository.save(role);
    }

    
}
