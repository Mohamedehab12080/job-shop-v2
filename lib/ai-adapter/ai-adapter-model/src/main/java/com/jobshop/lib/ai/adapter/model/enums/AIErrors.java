package com.jobshop.lib.ai.adapter.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;


@Getter
@AllArgsConstructor
@Accessors(fluent = true)
public enum AIErrors implements Errors {
    ;

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;

}
