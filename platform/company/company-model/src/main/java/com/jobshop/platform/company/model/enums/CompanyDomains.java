package com.jobshop.platform.company.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CompanyDomains implements Domains {
    COMPANY(2301, "jobshop.platform.company.company"),
    COMPANY_FIELD(2302, "jobshop.platform.company.company-field"),
    EMPLOYER(2303, "jobshop.platform.company.employer");

    private final Integer id;
    private final String destination;
}
