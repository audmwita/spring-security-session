package com.example.securitydemo.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service 
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;
    private final SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();

    public AuthService(AuthenticationManager authenticationManager){
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = new HttpSessionSecurityContextRepository();
    }

    public void login(
        String username, String password,
        HttpServletRequest request,
        HttpServletResponse response
    ){

        // 1. Create the authentication request.
        UsernamePasswordAuthenticationToken authenticationToken = 
        new UsernamePasswordAuthenticationToken(username, password);

        // 2. Authenticate the user.

        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        // 3. Create a new SecurityContext.
        SecurityContext securityContext =  SecurityContextHolder.createEmptyContext();

        // 4. Put the authenticated user inside the context.
        securityContext.setAuthentication(authentication);

        // 5. Set the context for the current request.
        SecurityContextHolder.setContext(securityContext);

        // 6. Save the context into the HTTP session
        securityContextRepository.saveContext(securityContext, request, response);



    }

    public void logout(HttpServletRequest request, HttpServletResponse response){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        logoutHandler.logout(request, response, authentication);
    }
    
}
