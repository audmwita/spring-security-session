package com.example.securitydemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

import com.example.securitydemo.security.CustomUserDetailsService;

@Configuration 
public class SecurityConfig {
    
    @Bean 
    public SecurityFilterChain securityFilterChain(
        HttpSecurity http, SecurityContextRepository securityContextRepository
    ) throws Exception{
        return http

        .csrf(csrf->csrf.disable())
        .securityContext(context -> context
            .securityContextRepository(securityContextRepository)
        )
        .authorizeHttpRequests( auth -> auth 

            .requestMatchers(
                "/api/auth/login",
                "/api/auth/logout",
                "/api/auth/register",
                "/api/public/hello"
            ).permitAll()

            .requestMatchers("/api/admin/**").hasRole("ADMIN")
            .requestMatchers("/api/manager/**").hasAnyRole("ADMIN","MANAGER")
            .requestMatchers("/api/users/**").hasRole("USER")

            .anyRequest().authenticated()

        ).build();
    }


    @Bean 
    public PasswordEncoder passwordEncoder(){
        return  new BCryptPasswordEncoder();
    }

    @Bean 
    public AuthenticationProvider authenticationProvider(
        CustomUserDetailsService userDetailsService, PasswordEncoder passwordEncoder
    ){

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        return provider;


    }

    @Bean 
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{

        return configuration.getAuthenticationManager();

    }

    @Bean
    public SecurityContextRepository securityContextRepository(){
        return new HttpSessionSecurityContextRepository();
    }

}
