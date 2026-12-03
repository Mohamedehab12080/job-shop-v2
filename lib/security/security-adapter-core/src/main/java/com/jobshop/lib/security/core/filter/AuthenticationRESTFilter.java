package com.jobshop.lib.security.core.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.jobshop.lib.security.api.service.filter.AuthenticationFilterService;
import com.jobshop.lib.security.core.error.SecurityErrorResponses;

import java.io.IOException;

import static com.jobshop.lib.common.model.enums.AppHeaders.X_ALGOORA_SERVICE_AUTH;

@Component
@AllArgsConstructor
@Slf4j
public class AuthenticationRESTFilter extends OncePerRequestFilter {
    private final AuthenticationFilterService filterService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        String path = request.getRequestURI().substring(request.getContextPath().length());
        String authorizationServiceHeader = request.getHeader(X_ALGOORA_SERVICE_AUTH.restHeader);

        try {
            if (authorizationServiceHeader != null && !authorizationServiceHeader.isBlank())
                filterService.filterServiceAuthentication(request, response, filterChain);
            else if (authorizationHeader != null) {
                if (path.startsWith("/internal"))
                    filterService.filterInternalRequest(request, response, filterChain);
                else
                    filterService.filterJWTRequest(request, response, filterChain);
            }
        } catch (RuntimeException ex) {
            // an invalid, malformed or expired token, an unknown user, wrong Basic credentials: thrown here, before
            // MVC, these escaped to the container (403 without a body)
            log.error("{} {}: the request is not authenticated: {}: {}", request.getMethod(), path,
                    ex.getClass().getSimpleName(), ex.getMessage());
            SecurityContextHolder.clearContext();
            SecurityErrorResponses.unAuthenticated(response);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
