package com.jobshop.platform.matching.adapter.ai.config;

import com.jobshop.lib.ai.adapter.model.config.AbstractAIAdapterConfig;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "jobshop.platform.matching.ai")
public class MatchingAiProperties extends AbstractAIAdapterConfig {
    private String baseUrl = "http://localhost:5000";
    private int timeoutMs = 5000;
    private boolean fallbackEnabled = true;
}
