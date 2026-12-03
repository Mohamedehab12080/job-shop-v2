package com.jobshop.platform.file.annotation.imports;

import com.jobshop.platform.file.model.config.FileVariables;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportFileRepository.Root.class)
public @interface ImportFileRepository {

    @EntityScan(basePackages = {
            FileVariables.MODULE_PATH + ".model.entity",
            "com.jobshop.lib.service.context.model.entity"
    })
    @EnableJpaRepositories(basePackages = {FileVariables.MODULE_PATH + ".repository.jpa"})
    @ComponentScan(basePackages = {
            FileVariables.MODULE_PATH + ".repository",
            FileVariables.MODULE_PATH + ".repository.query"
    })
    class Root {
    }
}
