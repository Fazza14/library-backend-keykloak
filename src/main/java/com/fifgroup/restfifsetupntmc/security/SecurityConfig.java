package com.fifgroup.restfifsetupntmc.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Menonaktifkan CSRF karena kita menggunakan stateless JWT
                .csrf(csrf -> csrf.disable())

                // Aturan Otorisasi Endpoint
                .authorizeHttpRequests(auth -> auth
                        // Izinkan Swagger / OpenAPI jika digunakan
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                        // Mengamankan seluruh API Buku dan Stok agar wajib login (membawa token Keycloak)
                        .requestMatchers("/api/books/**").authenticated()
                        .requestMatchers("/api/book-stocks/**").authenticated()

                        // Sisanya wajib autentikasi
                        .anyRequest().authenticated()
                )

                // Konfigurasi aplikasi sebagai OAuth2 Resource Server (JWT)
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> {})
                );

        return http.build();
    }
}