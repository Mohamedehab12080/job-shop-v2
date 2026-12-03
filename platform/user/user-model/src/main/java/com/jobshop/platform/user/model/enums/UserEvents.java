package com.jobshop.platform.user.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum UserEvents implements Events {
    USER_REGISTERED(210101, UserDomains.USER),
    PASSWORD_RESET_REQUESTED(210201, UserDomains.AUTH);

    private final Integer id;
    private final Domains domain;
}
