package com.jobshop.lib.sql.db.adapter.annotation;

import com.jobshop.lib.sql.db.adapter.annotation.imports.HibernateAuditImport;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import com.jobshop.lib.sql.db.adapter.annotation.config.SQLDBAdapterConfig;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportSQLDBAdapter.Root.class)
public @interface ImportSQLDBAdapter {

    @Configuration
    @Import({SQLDBAdapterConfig.class, HibernateAuditImport.class})
    class Root {

    }
}
