package com.example.securitydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class TestController {
    @GetMapping("/api/public/hello")
    public String publicHello() {
        return "Hello! This endpoint is public.";
    }

    @GetMapping("/api/users")
    public String getUsers() {
        return "Welcome! You have accessed a protected endpoint.";
    }
}
