package com.jobshop.lib.proxy.core.service.interceptor;

import com.jobshop.lib.proxy.model.config.AbstractProxyConfig;
import com.jobshop.lib.proxy.model.config.InternalServiceConfig;
import com.jobshop.lib.session.api.service.RequestContext;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static com.jobshop.lib.common.model.enums.AppHeaders.X_JOBSHOP_SERVICE_AUTH;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.BEARER_USER_TOKEN;

@Component
@AllArgsConstructor
@Slf4j
public class ServiceAuthRestClientInterceptor implements ClientHttpRequestInterceptor {
    private final AbstractProxyConfig proxyConfig;
    private final RequestContext requestContext;

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
        InternalServiceConfig internalService = proxyConfig.getInternalService();
        if (internalService == null || internalService.getUsername() == null || internalService.getPassword() == null)
            throw new IllegalStateException("internal-service.username/password is not configured in this service's proxy configuration");

        request.getHeaders().set(X_JOBSHOP_SERVICE_AUTH.restHeader, "Basic " + internalService.getInternalRESTBasicToken());

        // Relay the current user's token, so the called service runs the request as the same user
        String bearerUserToken = requestContext.get(BEARER_USER_TOKEN);
        if (bearerUserToken != null && !bearerUserToken.isBlank())
            request.getHeaders().set(HttpHeaders.AUTHORIZATION, bearerUserToken);
        else
            log.info("Bearer user token is not available in the request context. The request will be sent without user authentication.");

        return execution.execute(request, body);
    }
}
