package com.example.securitydemo.service;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.securitydemo.entity.Role;
import com.example.securitydemo.entity.User;
import com.example.securitydemo.repository.RoleRepository;
import com.example.securitydemo.repository.UserRepository;

@Service 
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.roleRepository=roleRepository;
    }

    @Transactional 
    public void registerUser(String username, String email, String rawPassword){

        if(userRepository.existsByUsername(username)){
            throw new IllegalArgumentException("username already exists");
        }

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists.");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
        .orElseThrow(
            () -> new IllegalStateException("Default ROLE_USER does not exist")
        );

        // create a new useer

        User user = new User();

        user.setUsername(username);
        user.setEmail(email);
        
        // hash the password

        String hashedPassword = passwordEncoder.encode(rawPassword);

        user.setPassword(hashedPassword);
        user.setRoles(Set.of(userRole));

        userRepository.save(user);



        
    }

    @Transactional
    public void assignRole(Long userId, String roleName) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() ->
                        new IllegalArgumentException("Role not found."));

        user.getRoles().add(role);

        userRepository.save(user);
    }
}
