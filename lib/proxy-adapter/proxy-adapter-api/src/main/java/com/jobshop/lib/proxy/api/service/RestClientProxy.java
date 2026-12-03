package com.jobshop.lib.proxy.api.service;

import org.springframework.web.client.RestClient;

/**
 * Implemented by REST flavor proxy services so that {@link ModuleProxyService} can hand them the
 * {@link RestClient} built from the consuming module's proxy configuration.
 * <p>
 * The setter is invoked through the bean reference, so it works regardless of whether the bean is
 * wrapped in an AOP proxy (for example by {@code @LogClass}).
 */
public interface RestClientProxy {

    void setRestClient(RestClient restClient);
}
