package com.jobshop.lib.security.annotation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import com.jobshop.lib.security.model.config.AbstractSecurityAdapterConfig;

import java.util.Arrays;
import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.lib.security")
@PropertySource("classpath:config/library/security-adapter.properties")
public class SecurityAdapterConfig extends AbstractSecurityAdapterConfig {


}
