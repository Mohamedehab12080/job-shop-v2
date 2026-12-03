package com.jobshop.lib.security.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum SecurityDomains implements Domains {
    JWT_TOKEN(1001, null),
    INTERNAL_REQUEST(1002, null);

    private final Integer id;
    private final String destination;
}
