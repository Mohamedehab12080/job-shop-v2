package com.jobshop.lib.logger.annotation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import com.jobshop.lib.logger.model.config.AbstractLoggerAdapterConfig;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.lib.logger")
@PropertySource(value = "classpath:config/library/logger-adapter.properties", ignoreResourceNotFound = true)
public class LoggerAdapterConfig extends AbstractLoggerAdapterConfig {

}
