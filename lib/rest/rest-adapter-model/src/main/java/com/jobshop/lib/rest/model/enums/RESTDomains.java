package com.jobshop.lib.rest.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum RESTDomains implements Domains {
    REST(2001, null);

    private final Integer id;
    private final String destination;
}
