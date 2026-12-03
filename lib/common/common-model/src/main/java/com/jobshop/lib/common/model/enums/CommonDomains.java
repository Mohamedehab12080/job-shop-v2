package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum CommonDomains implements Domains {
    COMMON(1401, "com.jobshop.lib.common");
    public static final String COMMON_TOPIC_NAME="#{T(com.jobshop.lib.common.model.enums.CommonDomains).COMMON.destination()}";
    private final Integer id;
    private final String destination;
}
