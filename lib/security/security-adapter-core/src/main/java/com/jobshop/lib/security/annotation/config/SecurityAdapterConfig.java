package com.jobshop.lib.security.annotation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import com.jobshop.lib.security.model.config.AbstractSecurityAdapterConfig;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.lib.security")
@PropertySources({
        @PropertySource(value = "classpath:application.properties", ignoreResourceNotFound = true),
        @PropertySource(value = "classpath:config/library/security-adapter.properties", ignoreResourceNotFound = true)
})
public class SecurityAdapterConfig extends AbstractSecurityAdapterConfig {


}
