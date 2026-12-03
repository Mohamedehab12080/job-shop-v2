package com.jobshop.lib.security.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractSecurityAdapterConfig {
    /**
     * Paths reachable without a token, in Spring MVC PathPattern syntax (Spring Security 7 builds a
     * PathPatternRequestMatcher for each): "**" is only allowed as the last segment, e.g. "/swagger-ui/**";
     * a "**" followed by more segments is rejected and stops the service at startup.
     */
    private List<String> publicPaths = new ArrayList<>();
    private String jwtSalt;
    private Long expirationTimeInHours = 24L;
}
