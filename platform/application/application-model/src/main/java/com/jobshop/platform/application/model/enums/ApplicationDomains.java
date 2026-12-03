package com.jobshop.platform.application.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationDomains implements Domains {
    APPLICATION(2601, ApplicationDomains.APPLICATION_DESTINATION);

    public static final String APPLICATION_DESTINATION = "jobshop.platform.application.application";

    private final Integer id;
    private final String destination;
}
