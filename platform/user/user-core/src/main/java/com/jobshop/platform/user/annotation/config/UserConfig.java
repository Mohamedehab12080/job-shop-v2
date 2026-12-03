package com.jobshop.platform.user.annotation.config;

import com.jobshop.platform.user.model.config.AbstractUserConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.platform.user")
public class UserConfig extends AbstractUserConfig {

    @Bean
    public RoleHierarchy jobShopRoleHierarchy() {
        return RoleHierarchyImpl.fromHierarchy("ROLE_ADMIN > ROLE_EMPLOYER\nROLE_EMPLOYER > ROLE_JOB_SEEKER");
    }
}
