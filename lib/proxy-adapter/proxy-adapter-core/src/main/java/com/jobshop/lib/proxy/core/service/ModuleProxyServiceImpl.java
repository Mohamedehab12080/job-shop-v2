package com.jobshop.lib.proxy.core.service;

import com.jobshop.lib.proxy.core.service.interceptor.ServiceAuthRestClientInterceptor;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.jobshop.lib.proxy.api.service.ModuleProxyService;
import com.jobshop.lib.proxy.model.config.AbstractProxyConfig;
import com.jobshop.lib.proxy.model.config.ProxyConfig;

import java.lang.reflect.Proxy;

@Service
@AllArgsConstructor
public class ModuleProxyServiceImpl implements ModuleProxyService {
    private final ApplicationContext appContext;
    private final RestClient.Builder restClientBuilder;
    private final ObjectProvider<AbstractProxyConfig> proxyConfigProvider;
    private final ServiceAuthRestClientInterceptor serviceAuthInterceptor;

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getProxy(String moduleName, Class<T> proxyInterface) {
        ProxyConfig proxyConfig = moduleProxyConfig(moduleName);

        return (T) Proxy.newProxyInstance(
                proxyInterface.getClassLoader(),
                new Class<?>[]{proxyInterface},
                new LazyProxyHandler<>(moduleName, proxyInterface, proxyConfig, appContext, restClientBuilder, serviceAuthInterceptor));
    }

    private ProxyConfig moduleProxyConfig(String moduleName) {
        AbstractProxyConfig config = proxyConfigProvider.getIfAvailable();
        if(config == null) {
            throw new RuntimeException("No " + AbstractProxyConfig.class.getSimpleName() +
                    " implementation is registered for this service, cannot resolve proxy for module: " + moduleName);
        }
        if(config.getProxies() == null || !config.getProxies().containsKey(moduleName)) {
            throw new RuntimeException("Proxy configuration not found for module: " + moduleName);
        }
        return config.getProxies().get(moduleName);
    }
}