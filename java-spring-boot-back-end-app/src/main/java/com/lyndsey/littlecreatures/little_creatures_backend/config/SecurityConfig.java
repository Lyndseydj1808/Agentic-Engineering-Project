package com.lyndsey.littlecreatures.little_creatures_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

// Tells Spring: "This class contains setup instructions. Read it at startup."
@Configuration
public class SecurityConfig {

    // Tells Spring: "Run this method, keep the object it returns, and use it
    // as the app's security rulebook." Spring Security looks for a
    // SecurityFilterChain Bean and uses it to guard every incoming request.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Turn off CSRF protection. Safe for now because there are no
                // cookie-based logins to hijack, and leaving it on would block
                // POST/PUT/DELETE requests from the React app.
                .csrf(csrf -> csrf.disable())

                // Turn on CORS using the guest list defined in the method below.
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // Authorization rules: let every request through, no login required.
                // Change this line when you add real authentication.
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                );
        // Build the finished rulebook and hand it to Spring.
        return http.build();
    }

    // Another Bean: the CORS guest list. Spring Security picks it up
    // because the filter chain above points to it.
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}