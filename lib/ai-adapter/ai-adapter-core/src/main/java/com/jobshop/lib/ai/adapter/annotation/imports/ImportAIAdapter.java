package com.jobshop.lib.ai.adapter.annotation.imports;

import com.jobshop.lib.ai.adapter.annotation.config.AIAdapterConfig;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(value = {ImportAIAdapter.Root.class})
public @interface ImportAIAdapter {

    @Import(value = {AIAdapterConfig.class})
    class Root {

    }
}
