package com.jobshop.lib.proxy.core.service;

import com.jobshop.lib.proxy.core.service.interceptor.ServiceAuthRestClientInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;
import com.jobshop.lib.proxy.api.service.RestClientProxy;
import com.jobshop.lib.proxy.model.config.ProxyAdapterVariables;
import com.jobshop.lib.proxy.model.config.ProxyConfig;
import com.jobshop.lib.proxy.model.enums.ClientTypes;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/**
 * Defers the proxy bean lookup to the first call. A local proxy pulls in the whole module it
 * fronts, which may in turn depend on the caller, so resolving it while the caller is still
 * being constructed would report a bean dependency cycle. By the time a method is actually
 * invoked both sides are fully initialized.
 */
@Slf4j
public class LazyProxyHandler<T> implements InvocationHandler {
    private final String moduleName;
    private final Class<T> proxyInterface;
    private final ProxyConfig proxyConfig;
    private final ApplicationContext appContext;
    private final RestClient.Builder restClientBuilder;
    private final ServiceAuthRestClientInterceptor serviceAuthInterceptor;
    private volatile T target;

    public LazyProxyHandler(String moduleName, Class<T> proxyInterface,
                            ProxyConfig proxyConfig, ApplicationContext appContext,
                            RestClient.Builder restClientBuilder,
                            ServiceAuthRestClientInterceptor serviceAuthInterceptor) {
        this.moduleName = moduleName;
        this.proxyInterface = proxyInterface;
        this.proxyConfig = proxyConfig;
        this.appContext = appContext;
        this.restClientBuilder = restClientBuilder;
        this.serviceAuthInterceptor = serviceAuthInterceptor;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass() == Object.class) {
            switch (method.getName()) {
                case "equals":
                    return proxy == args[0];
                case "hashCode":
                    return System.identityHashCode(proxy);
                case "toString":
                    return proxyInterface.getSimpleName() + " proxy for module: " + moduleName;
                default:
                    break;
            }
        }

        try {
            return method.invoke(target(), args);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }

    private T target() {
        T resolved = this.target;
        if (resolved == null) {
            synchronized (this) {
                resolved = this.target;
                if (resolved == null) {
                    resolved = resolveProxyBean();
                    this.target = resolved;
                }
            }
        }
        return resolved;
    }

    private T resolveProxyBean() {
        String beanName = proxyConfig.getClientType() + "_" + moduleName + "_" +
                ProxyAdapterVariables.PROXY_SERVICE_BEAN_NAME_POSTFIX;

        // The proxy interface can have several implementations in the context (one per client type
        // or per module), so pick the one registered under the expected bean name.
        Map<String, T> beans = appContext.getBeansOfType(proxyInterface);
        T bean = beans.get(beanName);
        if (bean == null) {
            throw new RuntimeException("Proxy implementation not found for module: " + moduleName +
                    " and client type: " + proxyConfig.getClientType() + ", expected bean name: " + beanName +
                    ", available beans: " + beans.keySet());
        }

        if (proxyConfig.getClientType().equals(ClientTypes.REST)) {
            if (!(bean instanceof RestClientProxy restClientProxy))
                throw new RuntimeException("Proxy implementation for module: " + moduleName +
                        " does not implement " + RestClientProxy.class.getSimpleName());

            restClientProxy.setRestClient(getRestClient());
        }

        log.info("Proxy bean resolved for module: {} with client type: {}", moduleName, proxyConfig.getClientType());
        return bean;
    }

    public RestClient getRestClient() {
        if (proxyConfig.getRest() == null || proxyConfig.getRest().getBaseUrl() == null) {
            throw new RuntimeException("Proxy REST base-url is not configured for module: " + moduleName);
        }

        restClientBuilder.baseUrl(proxyConfig.getRest().getBaseUrl());
        restClientBuilder.requestInterceptor(serviceAuthInterceptor);
        try {
            String serializedBeanName = proxyConfig.getClientType() + "_" + moduleName + "_" +
                    ProxyAdapterVariables.BEAN_SERIALIZER_POSTFIX;
            SimpleModule serializer = appContext.getBean(serializedBeanName, SimpleModule.class);
            ObjectMapper mapper = appContext.getBean(ObjectMapper.class).copy()
                    .registerModule(serializer);

            MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter(mapper);
            restClientBuilder.messageConverters(converters -> {
                converters.removeIf(c -> c instanceof MappingJackson2HttpMessageConverter);
                converters.add(converter);
            });
            log.info("Custom serializer found for module: " + moduleName + ", using custom serialization.");
        } catch (NoSuchBeanDefinitionException e) {
            log.info("No custom serializer found for module: " + moduleName + ", using default serialization.");
        }

        log.info("RestClient for module: {} configured with base-url: {}", moduleName, proxyConfig.getRest().getBaseUrl());
        return restClientBuilder.build();
    }


}