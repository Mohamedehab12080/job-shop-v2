package com.jobshop.platform.catalog.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CatalogDomains implements Domains {
    SKILL(2201, "jobshop.platform.catalog.skill"),
    QUALIFICATION(2202, "jobshop.platform.catalog.qualification"),
    FIELD(2203, "jobshop.platform.catalog.field"),
    JOB_TEMPLATE(2204, "jobshop.platform.catalog.job-template");

    private final Integer id;
    private final String destination;
}
