package com.exam.config;

import com.exam.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           JwtFilter jwtFilter) throws Exception {

        http
            .cors(cors -> {})
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth

                // Preflight
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // ===== PUBLIC AUTH =====
                .requestMatchers(
                    "/api/admin/login",
                    "/api/vendors/login",
                    "/api/vendors/register",
                    "/api/customers/login",
                    "/api/customers/register"
                ).permitAll()

                // ===== CUSTOMER APIs (KEEP OPEN FOR SUBMISSION) =====
                .requestMatchers("/api/customers/**").permitAll()

                // ===== CUSTOMER + ADMIN =====
                .requestMatchers(HttpMethod.GET, "/api/vendors/service-type/**")
                    .hasAnyRole("CUSTOMER", "ADMIN")

                // ===== VENDOR BOOKINGS =====
                .requestMatchers(HttpMethod.GET, "/api/bookings/vendor/**")
                    .hasRole("VENDOR")

                .requestMatchers(HttpMethod.PATCH, "/api/bookings/**")
                    .hasRole("VENDOR")

                // ===== VENDOR ONLY =====
                .requestMatchers("/api/vendors/**")
                    .hasRole("VENDOR")

                // 🔥 FINAL FIX: allow remaining requests
                .anyRequest().permitAll()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
