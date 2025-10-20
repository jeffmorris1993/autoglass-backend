package com.safelite.autoglass.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class BearerSecurityConfig {

    @Value("${security.bearerToken}")
    private String bearer;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/**").permitAll()
                        .requestMatchers("/api/v1/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()
                        .requestMatchers("/checkout/sessions/**").permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .addFilterBefore(new StaticBearerFilter(bearer),
                        org.springframework.security.web.authentication.www.BasicAuthenticationFilter.class);
        return http.build();
    }
}
