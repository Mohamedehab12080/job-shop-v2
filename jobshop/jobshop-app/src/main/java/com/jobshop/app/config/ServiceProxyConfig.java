package com.jobshop.app.config;

import com.jobshop.lib.proxy.model.config.AbstractProxyConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Application proxy routing configuration holding {@code proxies} and {@code internal-service}
 * properties for {@link com.jobshop.lib.proxy.core.service.ModuleProxyServiceImpl}.
 */
@Configuration
@ConfigurationProperties(prefix = "com.jobshop.app")
public class ServiceProxyConfig extends AbstractProxyConfig {
}
