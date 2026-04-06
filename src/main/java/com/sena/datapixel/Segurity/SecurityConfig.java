package com.sena.datapixel.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityContextHolderFilter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Deshabilitar para que dejen registrar desde el front
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/registro", "/registrar", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated() // Todo lo demás pide login
                )
                .formLogin(form -> form
                        .loginPage("/") // Tu index es el login
                        .permitAll()
                )
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}