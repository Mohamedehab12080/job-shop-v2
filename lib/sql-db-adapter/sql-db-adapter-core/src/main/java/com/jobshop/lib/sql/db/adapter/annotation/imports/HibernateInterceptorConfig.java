package com.jobshop.lib.sql.db.adapter.annotation.imports;

import com.jobshop.lib.sql.db.adapter.core.interceptor.HibernateJpaInterceptor;
import com.jobshop.lib.sql.db.adapter.core.service.InterceptorServiceImpl;
import org.hibernate.cfg.AvailableSettings;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.Map;

@Configuration
@Import(InterceptorServiceImpl.class)
public class HibernateInterceptorConfig {
    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(HibernateJpaInterceptor interceptor) {
        return (Map<String, Object> hibernateProperties) -> {
            hibernateProperties.put(AvailableSettings.INTERCEPTOR, interceptor);
        };
    }
}
