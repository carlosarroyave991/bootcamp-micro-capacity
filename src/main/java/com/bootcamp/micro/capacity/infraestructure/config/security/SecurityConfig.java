package com.bootcamp.micro.capacity.infraestructure.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }


    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("POST", "/api/capacity").hasRole("admin")
                        .pathMatchers("POST", "/api/capacity/{id}/technologies").hasRole("admin")
                        .pathMatchers("POST","/api/capacities/associate").hasRole("admin")
                        .pathMatchers("GET","/api/capacities/bootcamp/**").hasAnyRole("admin","tutor","participant")
                        .pathMatchers("GET", "/api/capacities/all").hasAnyRole("admin","tutor","participant")
                        .pathMatchers("GET", "/api/capacity/{id}/technologies").hasAnyRole("admin","participant","tutor")
                        .pathMatchers("/actuator/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .anyExchange().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}