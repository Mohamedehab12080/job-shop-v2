package com.jobshop.lib.ai.adapter.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@Getter
@AllArgsConstructor
@Accessors(fluent = true)
public enum AIDomains implements Domains {
    AI(1801, null),
    ;

    private final Integer id;
    private final String destination;

}
