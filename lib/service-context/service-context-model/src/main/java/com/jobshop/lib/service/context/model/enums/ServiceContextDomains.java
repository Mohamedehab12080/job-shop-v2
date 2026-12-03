package com.jobshop.lib.service.context.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum ServiceContextDomains implements Domains {

    DOMAIN(1901, null),
    EVENT(1902, null),

    ;

    private final Integer id;
    private final String destination;
}
