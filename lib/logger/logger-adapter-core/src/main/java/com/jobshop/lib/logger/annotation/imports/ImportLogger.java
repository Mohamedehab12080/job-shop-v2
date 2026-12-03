package com.jobshop.lib.logger.annotation.imports;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import com.jobshop.lib.logger.annotation.config.LoggerAdapterConfig;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportLogger.Root.class)
public @interface ImportLogger {

    @Import(value = {LoggerAdapterConfig.class})
    @ComponentScan(basePackages = {"com.jobshop.lib.logger.core.aspect"})
    class Root {

    }
}
