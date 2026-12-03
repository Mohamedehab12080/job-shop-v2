package com.jobshop.lib.security.core.error;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authorization.AuthorityAuthorizationDecision;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import com.jobshop.lib.common.model.vto.ErrorVTO;
import com.jobshop.lib.security.model.enums.SecurityErrors;
import com.jobshop.lib.security.model.exception.AuthenticationException;
import com.jobshop.lib.security.model.exception.AuthorizationException;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

/**
 * The security errors only. Every other error (business, validation, MVC, unexpected) is answered by rest-adapter-core's
 * RESTGlobalExceptionHandler.
 * <ul>
 *     <li>401 {@link SecurityErrors#UN_AUTHENTICATED_REQ}: the request carries no valid token.</li>
 *     <li>403 {@link SecurityErrors#UN_AUTHORIZED_REQ}: the token is valid but does not carry the API scope.</li>
 * </ul>
 */
@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RESTGlobalExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorVTO> handleAuthenticationException(AuthenticationException _ex, WebRequest request) {
        log.error("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return unAuthenticated();
    }

    @ExceptionHandler(AuthorizationException.class)
    public ResponseEntity<ErrorVTO> handleAuthorizationException(AuthorizationException _ex, WebRequest request) {
        log.error("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return unAuthorized();
    }

    /**
     * A {@code @Secured} scope check failed. The caller's authentication is checked first (401 without a valid token);
     * an authenticated caller lacks the API scope (403).
     */
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorVTO> handleAuthorizationDeniedException(AuthorizationDeniedException _ex,
                                                                       WebRequest request) {
        if (!isAuthenticated()) {
            log.error("{}: the request is not authenticated", _ex.getClass().getSimpleName());
            return unAuthenticated();
        }

        // the result type depends on the AuthorizationManager that denied the call: a blind cast would fail here
        if (_ex.getAuthorizationResult() instanceof AuthorityAuthorizationDecision decision) {
            List<String> scopeIds = decision.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
            log.error("{}: Access Denied for Scopes: {}", _ex.getClass().getSimpleName(), scopeIds);
        } else
            log.error("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return unAuthorized();
    }

    /** A real (not anonymous) authentication in the security context. */
    private static boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    private static ResponseEntity<ErrorVTO> unAuthenticated() {
        return ResponseEntity.status(UNAUTHORIZED).body(ErrorVTO.of(SecurityErrors.UN_AUTHENTICATED_REQ));
    }

    private static ResponseEntity<ErrorVTO> unAuthorized() {
        return ResponseEntity.status(FORBIDDEN).body(ErrorVTO.of(SecurityErrors.UN_AUTHORIZED_REQ));
    }
}
