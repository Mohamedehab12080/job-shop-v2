package com.jobshop.lib.session.annotation.imports;

import org.springframework.context.annotation.Import;
import com.jobshop.lib.session.core.service.ListThreadLocalRequestContext;
import com.jobshop.lib.session.core.service.ThreadLocalRequestContext;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportRequestContext.Root.class})
public @interface ImportRequestContext {

    @Import(value = {ThreadLocalRequestContext.class, ListThreadLocalRequestContext.class})
    class Root {

    }
}
