package com.jobshop.platform.user.model.config;

import lombok.Data;

@Data
public abstract class AbstractUserConfig {
    private int passwordResetExpirationMinutes = 60;
    private int emailVerificationExpirationHours = 24;
    private String frontendBaseUrl = "http://localhost:3000";
}
