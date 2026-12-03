package com.jobshop.lib.security.annotation.imports;

import com.jobshop.lib.security.mock.service.MockJWTService;
import com.jobshop.lib.security.mock.service.MockUserDetailsService;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportSecurityAdapterMock.Root.class})
public @interface ImportSecurityAdapterMock {

    @ImportSecurityAdapter
    @Import(value = {MockUserDetailsService.class, MockJWTService.class})
    class Root {

    }
}
