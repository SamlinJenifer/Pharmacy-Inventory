package com.StatisticalSoftware.Pharmecy_Inventory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Allow access to static resources and your HTML
            .authorizeHttpRequests(auth -> auth
            		 .requestMatchers(
                             "/api/auth/**",
                             "/branches/**",
                             "/inventory/**",
                             "/medicines/**",
                             "/purchaseOrders/**",
                             "/suppliers/**",
                             "/login.html",
                             "/css/**",
                             "/js/**",
                             "/images/**","/WEB-INF/views"
                         ).permitAll()
                .anyRequest().permitAll()
            )
     .csrf(csrf -> csrf.disable()) // Disable CSRF for simplicity
//            .formLogin().disable() // Disable Spring Security default login page
//            .httpBasic().disable() // Disable HTTP Basic auth
        .formLogin(login -> login.disable())

        // No logout redirection needed
        .logout(logout -> logout.disable())

        // Allow frames and embedded JSPs
        .headers(headers -> headers.frameOptions(frame -> frame.disable()));
        return http.build();
    }
}
