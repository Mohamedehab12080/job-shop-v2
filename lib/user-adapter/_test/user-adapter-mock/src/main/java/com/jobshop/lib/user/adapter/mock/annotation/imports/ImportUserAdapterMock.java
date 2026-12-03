package com.jobshop.lib.user.adapter.mock.annotation.imports;

import com.jobshop.lib.user.adapter.mock.core.service.MockSyncedUserAdapterService;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportUserAdapterMock.Root.class})
public @interface ImportUserAdapterMock {

    @EntityScan(basePackages = "com.jobshop.lib.user.adapter.model.entity")
    @Import(value = {MockSyncedUserAdapterService.class})
    class Root {

    }
}
