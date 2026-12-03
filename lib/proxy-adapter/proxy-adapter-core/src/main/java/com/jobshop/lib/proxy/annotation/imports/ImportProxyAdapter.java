package com.jobshop.lib.proxy.annotation.imports;

import org.springframework.context.annotation.Import;
import com.jobshop.lib.proxy.core.service.ModuleProxyServiceImpl;
import com.jobshop.lib.proxy.core.service.interceptor.ServiceAuthRestClientInterceptor;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportProxyAdapter.Root.class})
public @interface ImportProxyAdapter {

    @Import(value = {ModuleProxyServiceImpl.class, ServiceAuthRestClientInterceptor.class})
    class Root {

    }
}
