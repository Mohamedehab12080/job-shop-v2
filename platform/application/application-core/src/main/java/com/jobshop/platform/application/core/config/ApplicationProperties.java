package com.jobshop.platform.application.core.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "jobshop.platform.application")
public class ApplicationProperties {
    private double minMatchRatio = 0.50;
}
