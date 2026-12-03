package com.jobshop.lib.security.core.error;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.model.vto.ErrorVTO;
import com.jobshop.lib.security.model.enums.SecurityErrors;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * The security errors raised in the filter chain, before a controller is reached (no {@code @ControllerAdvice} can
 * answer them). Same status codes and bodies as {@link RESTGlobalExceptionHandler}:
 * <ul>
 *     <li>401 {@link SecurityErrors#UN_AUTHENTICATED_REQ}: no token, or a token that is not valid.</li>
 *     <li>403 {@link SecurityErrors#UN_AUTHORIZED_REQ}: an authenticated request that a URL rule denies.</li>
 * </ul>
 */
public final class SecurityErrorResponses {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private SecurityErrorResponses() {
    }

    /** Spring Security's entry point when the request carries no authentication (its default answers 403, no body). */
    public static AuthenticationEntryPoint unAuthenticatedEntryPoint() {
        return (request, response, ex) -> unAuthenticated(response);
    }

    /** Spring Security's handler when an authenticated request is denied by a URL rule. */
    public static AccessDeniedHandler unAuthorizedHandler() {
        return (request, response, ex) -> write(response, HttpStatus.FORBIDDEN,
                SecurityErrors.UN_AUTHORIZED_REQ);
    }

    /** 401 {@link SecurityErrors#UN_AUTHENTICATED_REQ}. */
    public static void unAuthenticated(HttpServletResponse response) throws IOException {
        write(response, HttpStatus.UNAUTHORIZED, SecurityErrors.UN_AUTHENTICATED_REQ);
    }

    private static void write(HttpServletResponse response, HttpStatus status, SecurityErrors error) throws IOException {
        if (response.isCommitted())
            return;
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.getWriter().write(MAPPER.writeValueAsString(ErrorVTO.of(error)));
        response.getWriter().flush();
    }
}
