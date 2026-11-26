package com.example.securitydemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.securitydemo.dto.AssignRoleRequest;
import com.example.securitydemo.service.UserService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/admin/users")
public class RoleController {

    private final UserService userService;

    public RoleController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/{userId}/roles")
    public ResponseEntity<String> assignRole(@PathVariable Long userId, @Valid  @RequestBody AssignRoleRequest request){
        userService.assignRole(userId, request.getRoleName());
        return ResponseEntity.ok("Role assigned successfully.");
    }
    
}
