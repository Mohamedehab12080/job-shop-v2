package com.jobshop.lib.security.annotation.config;

import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import com.jobshop.lib.security.core.error.SecurityErrorResponses;
import com.jobshop.lib.security.core.filter.AuthenticationRESTFilter;
import com.jobshop.lib.security.model.config.AbstractSecurityAdapterConfig;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
@ImportAutoConfiguration(SecurityAutoConfiguration.class)
@AllArgsConstructor
public class SecurityConfiguration {
    private final AbstractSecurityAdapterConfig securityAdapterConfig;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationRESTFilter jwtFilter) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable)
                // same rules as rest-adapter-core's RESTWebConfig, applied here so that the 401 / 403 answered before MVC
                // also carry the CORS headers (a browser cannot read them otherwise)
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(request -> {
                    for (String path : securityAdapterConfig.getPublicPaths()) {
                        request.requestMatchers(path).permitAll();
                    }
                    request.anyRequest().authenticated();
                })
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // the defaults answer 403 without a body; the services answer the security errors as ErrorVTO
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint(SecurityErrorResponses.unAuthenticatedEntryPoint())
                        .accessDeniedHandler(SecurityErrorResponses.unAuthorizedHandler()))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    private static CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
