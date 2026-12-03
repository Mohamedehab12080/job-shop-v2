package com.jobshop.platform.jobseeker.annotation.imports;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Configuration
@EnableJpaRepositories(basePackages = {"com.jobshop.platform.jobseeker.repository.jpa"})
@EntityScan(basePackages = {"com.jobshop.platform.jobseeker.model.entity"})
@ComponentScan(basePackages = {
        "com.jobshop.platform.jobseeker.repository.impl"
})
public @interface ImportJobSeekerRepository {
}
