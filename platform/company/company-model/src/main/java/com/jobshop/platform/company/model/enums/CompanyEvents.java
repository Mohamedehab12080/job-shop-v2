package com.jobshop.platform.company.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.company.model.enums.CompanyDomains.EMPLOYER;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CompanyEvents implements Events {
    EMPLOYER_PROVISIONED(230301, EMPLOYER);

    private final Integer id;
    private final Domains domain;
}
