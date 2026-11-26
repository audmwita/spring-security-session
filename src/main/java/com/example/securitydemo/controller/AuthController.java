package com.example.securitydemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.securitydemo.dto.LoginRequest;
import com.example.securitydemo.dto.RegisterRequest;
import com.example.securitydemo.service.AuthService;
import com.example.securitydemo.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;


@RestController 
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService ,AuthService authService){
        this.userService=userService;
        this.authService=authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request){
        userService.registerUser(request.getUsername(), request.getEmail(), request.getPassword());

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body("User registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request,
        HttpServletRequest httpRequest, HttpServletResponse httpResponse
    ){

        authService.login(request.getUsername(), request.getPassword(), httpRequest, httpResponse);

        return  ResponseEntity.ok("Login Successful");

    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout( HttpServletRequest request, HttpServletResponse response) {
        authService.logout(request, response);
        return ResponseEntity.ok("Logout successful.");
}
    
}
