package com.jobshop.lib.security.core.service.filter;

import com.jobshop.lib.proxy.model.config.AbstractProxyConfig;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.api.service.filter.AuthenticationFilterService;
import com.jobshop.lib.security.core.mapper.SecurityMapper;
import com.jobshop.lib.security.model.enums.SecurityErrors;
import com.jobshop.lib.security.model.exception.AuthorizationException;
import com.jobshop.lib.session.api.service.RequestContext;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.jobshop.lib.common.model.enums.AppHeaders.X_JOBSHOP_SERVICE_AUTH;
import static com.jobshop.lib.rest.model.config.ServiceAPIScopes.INTERNAL_SERVICE;
import static com.jobshop.lib.security.model.enums.SecurityErrors.*;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationRESTFilterService implements AuthenticationFilterService {
    private static final String BASIC_PREFIX = "Basic ";

    private final RequestContext requestContext;
    private final JWTService jwtService;
    private final UserDetailsService userDetailsService;
    private final SecurityMapper mapper;
    private final ObjectProvider<AbstractProxyConfig> proxyAdapterConfigProvider;

    @Override
    public void filterJWTRequest(Object... args) {
        HttpServletRequest request = (HttpServletRequest) args[0];
        UserDetails userDetails = parseJWT(args);
        UsernamePasswordAuthenticationToken authToken = mapper.toUser(userDetails);
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);
    }

    private UserDetails parseJWT(Object... args) {
        HttpServletRequest request = (HttpServletRequest) args[0];
        String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer "))
            throw new AuthorizationException(MISSING_TOKEN);

        String token = authorizationHeader.replace("Bearer ", "");

        requestContext.put(USER_TOKEN, token);
        requestContext.put(BEARER_USER_TOKEN, authorizationHeader);
        String username = jwtService.extractUserName(token);
        requestContext.put(USERNAME, username);
        List<Integer> roleIds = jwtService.extractRoleIds(token);
        requestContext.put(ROLES_IDS, roleIds);

        Long userId = ((Number) jwtService.extractClaim(token, USER_ID.label())).longValue();
        requestContext.put(USER_ID, userId);

        if (username == null)
            throw new AuthorizationException(SecurityErrors.MISSING_USERNAME);

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        if (userDetails == null)
            throw new AuthorizationException(SecurityErrors.USER_NOT_FOUND, username);

        Boolean isValid = (username.equals(userDetails.getUsername())
                && !jwtService.extractExpiration(token).before(new Date()));

        if (!isValid)
            throw new AuthorizationException(SecurityErrors.INVALID_TOKEN);

        return userDetails;
    }

    @Override
    public void filterInternalRequest(Object... args) {
        HttpServletRequest request = (HttpServletRequest) args[0];

        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authorization == null || !authorization.startsWith(BASIC_PREFIX))
            throw new BusinessException(MISSING_TOKEN);

        validateInternalBasicToken(authorization);
    }

    @Override
    public void filterServiceAuthentication(Object... args) {
        HttpServletRequest request = (HttpServletRequest) args[0];

        String serviceAuth = request.getHeader(X_JOBSHOP_SERVICE_AUTH.restHeader);
        if (serviceAuth == null || !serviceAuth.startsWith(BASIC_PREFIX))
            throw new BusinessException(BASIC_AUTH_INVALID);

        validateInternalBasicToken(serviceAuth);

        AbstractProxyConfig proxyConfig = proxyAdapterConfigProvider.getIfAvailable();
        if (proxyConfig == null || proxyConfig.getInternalService() == null)
            throw new BusinessException(BASIC_AUTH_INVALID);

        // Run the request as the relayed user (if any) in addition to the internal service scope
        Object principal = proxyConfig.getInternalService().getUsername();
        List<GrantedAuthority> authorities = new ArrayList<>();
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authorization != null && authorization.startsWith("Bearer ")) {
            UserDetails userDetails = parseJWT(args);
            principal = userDetails;
            authorities.addAll(userDetails.getAuthorities());
        }
        authorities.add(new SimpleGrantedAuthority(INTERNAL_SERVICE));

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(principal, null, authorities);
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);
    }

    private void validateInternalBasicToken(String basicAuthHeader) {
        AbstractProxyConfig proxyConfig = proxyAdapterConfigProvider.getIfAvailable();
        if (proxyConfig == null || proxyConfig.getInternalService() == null)
            throw new BusinessException(BASIC_AUTH_INVALID);
        String expectedToken = proxyConfig.getInternalService().getInternalRESTBasicToken();
        if (!basicAuthHeader.substring(BASIC_PREFIX.length()).trim().equals(expectedToken))
            throw new BusinessException(BASIC_AUTH_CREDENTIALS_INVALID);
    }
}
