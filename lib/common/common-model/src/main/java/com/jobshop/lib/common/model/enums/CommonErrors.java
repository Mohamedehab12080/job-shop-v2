package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;

import static com.jobshop.lib.common.model.enums.CommonDomains.COMMON;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum CommonErrors implements Errors {
    INVALID_DATE_RANGE_FROM_AFTER_TO(COMMON, "0001", "From date cannot be after To date","تاريخ البداية لا يمكن أن يكون بعد تاريخ النهاية"),
    INVALID_TIME_RANGE_FROM_AFTER_TO(COMMON, "0002", "From time cannot be after To time","وقت البداية لا يمكن أن يكون بعد وقت النهاية"),
    INVALID_VALUE_RANGE_MIN_AFTER_MAX(COMMON, "0003", "The maximum value must be greater than or equal to the minimum value.","يجب أن يكون الحد الأقصى للقيمة أكبر من أو يساوي الحد الأدنى للقيمة.");

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
}
