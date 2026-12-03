package com.jobshop.lib.ai.adapter.annotation.config;


import com.jobshop.lib.ai.adapter.model.config.AbstractAIAdapterConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.lib.ai-adapter")
@PropertySource("classpath:config/library/ai-adapter.properties")
public class AIAdapterConfig extends AbstractAIAdapterConfig {
}
