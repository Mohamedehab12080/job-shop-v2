package com.jobshop.platform.application.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.application.model.enums.ApplicationDomains.APPLICATION;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationEvents implements Events {
    APPLICATION_SUBMITTED(260101, APPLICATION),
    APPLICATION_DECIDED(260102, APPLICATION);

    private final Integer id;
    private final Domains domain;
}
