package com.jobshop.lib.rest.core.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.api.service.RequestContextHandler;
import org.springframework.beans.factory.ObjectProvider;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Locale;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;


@Component
@AllArgsConstructor
@Slf4j
public class InitRequestContextRESTFilter extends OncePerRequestFilter {
    private final RequestContext requestContext;
    /** Every RequestContextHandler bean; none is fine (a List would fail the startup when there is none). */
    private final ObjectProvider<RequestContextHandler> handlers;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Enumeration<String> headers = request.getHeaderNames();

        while (headers.hasMoreElements()) {
            String header = headers.nextElement();
            String value = request.getHeader(header);
            log.debug("Header: {} = {}", header, HttpHeaders.AUTHORIZATION.equalsIgnoreCase(header) ? "<hidden>" : value);

            if (HttpHeaders.ACCEPT_LANGUAGE.equalsIgnoreCase(header)) {
                AppLanguages lang;
                try {
                    lang = AppLanguages.valueOf(value.toUpperCase());
                } catch (IllegalArgumentException e) {
                    log.warn("Invalid language in request header: " + value + ", setting to default: " + AppLanguages.defaultLanguage());
                    lang = AppLanguages.defaultLanguage();
                }
                requestContext.put(REQUEST_LANGUAGE, lang);

            } else if (HttpHeaders.USER_AGENT.equalsIgnoreCase(header)) {
                requestContext.put(USER_AGENT, value);

            } else if (HttpHeaders.AUTHORIZATION.equalsIgnoreCase(header)) {
                if (!request.getRequestURI().startsWith("/internal")) {
                    String jwt = value.replace("Bearer ", "");
                    requestContext.put(USER_TOKEN, jwt);
                }
            }

        }

        if (!requestContext.containsKey(USER_TOKEN)) {
            log.info("no token put in the Context");
        }

        if (!requestContext.containsKey(USER_AGENT)) {
            log.info("no user agent put in the Context");
        }

        if (!requestContext.containsKey(REQUEST_LANGUAGE)) {
            requestContext.put(REQUEST_LANGUAGE, AppLanguages.defaultLanguage());
            log.info("Request Language not found, setting to default: " + AppLanguages.defaultLanguage());
        }
        String apiPath = request.getRequestURI();
        requestContext.put(REQUEST_TYPE, "REST");
        requestContext.put(REQUEST_DESTINATION, apiPath);
        try {
            // the business modules' own values (e.g. as-backend's store id)
            handlers.orderedStream().forEach(handler -> handler.initializeRestRequestContext(request, response));
            filterChain.doFilter(request, response);
        } finally {
            // the servlet thread is pooled: the next request on it must not see this request's user or token
            requestContext.clear();
        }
    }
}
