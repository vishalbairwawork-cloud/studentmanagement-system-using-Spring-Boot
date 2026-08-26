package com.cwm.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configures access rules for the application.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                // Allows POST, PUT, and DELETE requests from Postman without a CSRF token.
                .csrf(csrf -> csrf.disable())

                // Allows all requests while we are learning and testing the CRUD API.
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())

                .build();
    }
}