package com.jobshop.lib.security.annotation.imports;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import com.jobshop.lib.security.annotation.config.SecurityConfiguration;
import com.jobshop.lib.security.core.error.RESTGlobalExceptionHandler;
import com.jobshop.lib.security.core.filter.AuthenticationRESTFilter;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportSecurityAdapter.Root.class})
public @interface ImportSecurityAdapter {

    @ImportSecurityUtilities
    // RESTGlobalExceptionHandler: the security errors (401 JWT_TOKEN-0005, 403 JWT_TOKEN-0006); without it a failed
    // @Secured check falls into rest-adapter-core's catch-all (500 REST-0001)
    @Import(value = {SecurityConfiguration.class, AuthenticationRESTFilter.class, RESTGlobalExceptionHandler.class})
    @ComponentScan(basePackages = {"com.jobshop.lib.security.core.service", "com.jobshop.lib.security.core.mapper"})
    class Root {

    }
}
