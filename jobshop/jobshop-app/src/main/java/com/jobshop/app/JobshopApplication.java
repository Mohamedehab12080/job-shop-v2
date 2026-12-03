package com.jobshop.app;

import com.jobshop.lib.ai.adapter.annotation.imports.ImportAIAdapter;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.json.adapter.annotation.imports.ImportJSONAdapter;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.mq.annotation.imports.ImportArtemisMQAdapter;
import com.jobshop.lib.proxy.annotation.imports.ImportProxyAdapter;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.service.context.annotation.imports.ImportServiceContextRepository;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.platform.application.annotation.imports.ImportApplicationCore;
import com.jobshop.platform.application.annotation.imports.ImportApplicationRepository;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogCore;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogRepository;
import com.jobshop.platform.company.annotation.imports.ImportCompanyCore;
import com.jobshop.platform.company.annotation.imports.ImportCompanyRepository;
import com.jobshop.platform.file.annotation.imports.ImportFileCore;
import com.jobshop.platform.file.annotation.imports.ImportFileRepository;
import com.jobshop.platform.file.proxy.annotation.ImportFileProxy;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerCore;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerRepository;
import com.jobshop.platform.matching.adapter.ai.annotation.ImportAiMatchingAdapter;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingCore;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingRepository;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationCore;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationRepository;
import com.jobshop.platform.post.annotation.imports.ImportPostCore;
import com.jobshop.platform.post.annotation.imports.ImportPostRepository;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Job Shop modular monolith entry point wiring all shared infrastructure adapters (`lib/*`)
 * and all 9 PIMS-aligned platform modules (`user`, `catalog`, `company`, `job-seeker`,
 * `post`, `matching`, `application`, `notification`, `file`).
 */
@ImportCommon
@ImportLogger
@ImportJSONAdapter
@ImportRequestContext
@ImportRESTAdapter
@ImportProxyAdapter
@ImportSecurityAdapter
@ImportSQLDBAdapter
@ImportServiceContextRepository
@ImportArtemisMQAdapter
@ImportAIAdapter

// Platform Modules
@ImportUserRepository
@ImportUserCore
@ImportFileRepository
@ImportFileCore
@ImportFileProxy
@ImportCatalogRepository
@ImportCatalogCore
@ImportCompanyRepository
@ImportCompanyCore
@ImportJobSeekerRepository
@ImportJobSeekerCore
@ImportPostRepository
@ImportPostCore
@ImportMatchingRepository
@ImportAiMatchingAdapter
@ImportMatchingCore
@ImportApplicationRepository
@ImportApplicationCore
@ImportNotificationRepository
@ImportNotificationCore

@EnableScheduling
@SpringBootApplication
public class JobshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobshopApplication.class, args);
    }
}
