package com.example.project3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@org.springframework.context.annotation.Configuration
@EnableResilientMethods
public class Configuration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception{
        return http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(sm ->
                        sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers( "/api/v1/employee/get", "/api/v1/user/get").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/customer/add", "/api/v1/employee/add").permitAll()
                        .requestMatchers("/api/v1/customer/update","/api/v1/customer/delete", "/api/v1/account/update/{accountId}", "/api/v1/account/delete/{accountId}", "/api/v1/account/add", "/api/v1/account/get-my-account", "/api/v1/customer/deposit/{accountId}/{amount}" , "/api/v1/customer/transfer/{senderAccountId}/{receiverAccountId}/{amount}").hasAuthority("CUSTOMER")
                        .requestMatchers("/api/v1/employee/update","/api/v1/employee/delete", "/api/v1/employee/active-account/{accountId}", "/api/v1/customer/get", "/api/v1/account/get", "/api/v1/employee/block-account/{accountId}", "/api/v1/customer/get").hasAuthority("EMPLOYEE")
                        .anyRequest().authenticated()
                )
                .logout(logout -> logout
                        .logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )
                .httpBasic(basic -> {})
                .build();

    }
}

