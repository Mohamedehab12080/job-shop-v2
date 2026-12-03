package com.jobshop.platform.file.proxy.annotation;

import com.jobshop.platform.file.proxy.annotation.imports.LocalProxyImport;
import com.jobshop.platform.file.proxy.annotation.imports.RestClientProxyImport;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static com.jobshop.lib.proxy.model.config.ProxyAdapterVariables.REST_CLIENT_CLASS_PATH;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import({
        ImportFileProxy.RestClient.class,
        ImportFileProxy.Local.class
})
public @interface ImportFileProxy {

    @Import(RestClientProxyImport.class)
    @ConditionalOnClass(name = REST_CLIENT_CLASS_PATH)
    class RestClient {
    }

    @Import(LocalProxyImport.class)
    @ConditionalOnClass(name = "com.jobshop.platform.file.core.service.FileServiceImpl")
    class Local {
    }
}
