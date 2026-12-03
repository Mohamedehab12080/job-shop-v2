package com.jobshop.platform.user.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum UserDomains implements Domains {
    USER(2101, UserDomains.USER_DESTINATION),
    AUTH(2102, UserDomains.AUTH_DESTINATION),
    FOLLOW(2103, UserDomains.FOLLOW_DESTINATION),
    LOCATION(2104, UserDomains.LOCATION_DESTINATION);

    public static final String USER_DESTINATION = "jobshop.platform.user.user";
    public static final String AUTH_DESTINATION = "jobshop.platform.user.auth";
    public static final String FOLLOW_DESTINATION = "jobshop.platform.user.follow";
    public static final String LOCATION_DESTINATION = "jobshop.platform.user.location";

    private final Integer id;
    private final String destination;
}
