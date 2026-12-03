package com.jobshop.platform.matching.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum MatchingDomains implements Domains {
    MATCHING(2701, "jobshop.platform.matching.matching"),
    AI_RECOMMENDATION(2702, "jobshop.platform.matching.ai-recommendation");

    private final Integer id;
    private final String destination;
}
