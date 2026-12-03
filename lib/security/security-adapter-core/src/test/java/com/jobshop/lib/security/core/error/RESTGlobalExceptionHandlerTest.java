package com.jobshop.lib.security.core.error;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import com.jobshop.lib.security.model.enums.SecurityErrors;
import com.jobshop.lib.security.model.exception.AuthenticationException;
import com.jobshop.lib.security.model.exception.AuthorizationException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authorization.AuthorityAuthorizationDecision;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * A failed {@code @Secured} scope check: 403 JWT_TOKEN-0006 for a valid token without the scope, 401 JWT_TOKEN-0005
 * without a valid token.
 */
class RESTGlobalExceptionHandlerTest {

    @RestController
    static class SecuredController {
        @GetMapping("/secured")
        String secured() {
            throw new AuthorizationDeniedException("Access Denied",
                    new AuthorityAuthorizationDecision(false, AuthorityUtils.createAuthorityList("310101")));
        }

        @GetMapping("/authentication-failed")
        String authenticationFailed() {
            throw new AuthenticationException(SecurityErrors.INVALID_TOKEN);
        }

        @GetMapping("/authorization-failed")
        String authorizationFailed() {
            throw new AuthorizationException(SecurityErrors.BASIC_AUTH_CREDENTIALS_INVALID);
        }
    }

    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new SecuredController())
            .setControllerAdvice(new RESTGlobalExceptionHandler())
            .build();

    @AfterEach
    void clearContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void validTokenWithoutTheScope_is403() throws Exception {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "admin", null, AuthorityUtils.createAuthorityList("200101")));

        mvc.perform(get("/secured"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0006"));
    }

    @Test
    void noToken_is401() throws Exception {
        mvc.perform(get("/secured"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));
    }

    @Test
    void anonymous_is401() throws Exception {
        SecurityContextHolder.getContext().setAuthentication(new AnonymousAuthenticationToken(
                "key", "anonymousUser", AuthorityUtils.createAuthorityList("ROLE_ANONYMOUS")));

        mvc.perform(get("/secured"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));
    }

    @Test
    void authenticationException_is401() throws Exception {
        mvc.perform(get("/authentication-failed"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));
    }

    @Test
    void authorizationException_is403() throws Exception {
        mvc.perform(get("/authorization-failed"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0006"));
    }
}
