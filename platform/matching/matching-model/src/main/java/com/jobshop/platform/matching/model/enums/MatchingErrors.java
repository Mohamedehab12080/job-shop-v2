package com.jobshop.platform.matching.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.matching.model.enums.MatchingDomains.AI_RECOMMENDATION;
import static com.jobshop.platform.matching.model.enums.MatchingDomains.MATCHING;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum MatchingErrors implements Errors {
    POST_NOT_FOUND(MATCHING, "0001", "Job post {0} not found", "إعلان الوظيفة غير موجود {0}", 404),
    INVALID_RECOMMENDATION_INPUT(MATCHING, "0002", "At least one skill is required for recommendations", "يجب إدخال مهارة واحدة على الأقل", 400),
    AI_SERVICE_UNAVAILABLE(AI_RECOMMENDATION, "0001", "External AI recommendation service is currently unavailable", "خدمة التوصيات الذكية غير متاحة حالياً", 503);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
