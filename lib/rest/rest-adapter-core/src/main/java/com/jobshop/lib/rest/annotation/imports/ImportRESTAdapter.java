package com.jobshop.lib.rest.annotation.imports;

import org.springframework.context.annotation.Import;
import com.jobshop.lib.rest.annotation.config.RESTAdapterConfig;
import com.jobshop.lib.rest.annotation.config.RESTWebConfig;
import com.jobshop.lib.rest.core.error.RESTGlobalExceptionHandler;
import com.jobshop.lib.rest.core.filter.InitRequestContextRESTFilter;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportRESTAdapter.Root.class})
public @interface ImportRESTAdapter {

    @Import(value = {InitRequestContextRESTFilter.class, RESTGlobalExceptionHandler.class, RESTWebConfig.class,
            RESTAdapterConfig.class})
    class Root {

    }
}
