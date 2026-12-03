package com.jobshop.lib.security.core.filter;

import com.jobshop.lib.security.api.service.filter.AuthenticationFilterService;
import com.jobshop.lib.security.core.error.SecurityErrorResponses;
import com.jobshop.lib.security.model.enums.SecurityErrors;
import com.jobshop.lib.security.model.exception.AuthorizationException;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.InsufficientAuthenticationException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Security errors raised before MVC answer as {@code ErrorVTO}: 401 JWT_TOKEN-0005 without a valid token, 403
 * JWT_TOKEN-0006 for a URL rule that denies an authenticated request.
 */
class AuthenticationRESTFilterTest {

    private final AuthenticationFilterService filterService = mock(AuthenticationFilterService.class);
    private final AuthenticationRESTFilter filter = new AuthenticationRESTFilter(filterService);

    @Test
    void invalidToken_is401_andTheChainStops() throws Exception {
        doThrow(new AuthorizationException(SecurityErrors.INVALID_TOKEN))
                .when(filterService).filterJWTRequest(any(), any(), any());
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/users");
        request.addHeader("Authorization", "Bearer abc.def.ghi");
        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain chain = new MockFilterChain();

        filter.doFilter(request, response, chain);

        assertUnAuthenticated(response);
        assertNull(chain.getRequest(), "the request must not reach the controllers");
    }

    @Test
    void noToken_goesOnToSpringSecurity() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/users");
        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain chain = new MockFilterChain();

        filter.doFilter(request, response, chain);

        assertNotNull(chain.getRequest());
        verifyNoInteractions(filterService);
    }

    @Test
    void entryPoint_is401() throws Exception {
        MockHttpServletResponse response = new MockHttpServletResponse();
        SecurityErrorResponses.unAuthenticatedEntryPoint().commence(new MockHttpServletRequest(), response,
                new InsufficientAuthenticationException("no token"));
        assertUnAuthenticated(response);
    }

    @Test
    void accessDeniedHandler_is403() throws Exception {
        MockHttpServletResponse response = new MockHttpServletResponse();
        SecurityErrorResponses.unAuthorizedHandler().handle(new MockHttpServletRequest(), response,
                new AccessDeniedException("denied"));
        assertEquals(403, response.getStatus());
        assertEquals("JWT_TOKEN-0006", JsonPath.read(response.getContentAsString(), "$.code"));
    }

    private static void assertUnAuthenticated(MockHttpServletResponse response) throws Exception {
        assertEquals(401, response.getStatus());
        assertTrue(response.getContentType().startsWith("application/json"));
        String body = response.getContentAsString();
        assertEquals("JWT_TOKEN-0005", JsonPath.read(body, "$.code"));
        assertEquals("الطلب غير مصادق عليه", JsonPath.read(body, "$.messageAr"));
    }
}
