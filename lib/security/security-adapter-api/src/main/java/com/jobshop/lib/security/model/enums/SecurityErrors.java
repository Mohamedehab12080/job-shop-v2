package com.jobshop.lib.security.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;

import static com.jobshop.lib.security.model.enums.SecurityDomains.INTERNAL_REQUEST;
import static com.jobshop.lib.security.model.enums.SecurityDomains.JWT_TOKEN;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum SecurityErrors implements Errors {
    USER_NOT_FOUND(JWT_TOKEN, "0001", "User {0} not Found",""),
    MISSING_TOKEN(JWT_TOKEN, "0002", "Missing or Non Bearer Authorization Token in the Request",""),
    MISSING_USERNAME(JWT_TOKEN, "0003", "Missing username in the JWT Token",""),
    INVALID_TOKEN(JWT_TOKEN, "0004", "Invalid Authorization Token provided",""),
    UN_AUTHENTICATED_REQ(JWT_TOKEN, "0005", "Request isn't Authenticated", "الطلب غير مصادق عليه"),
    UN_AUTHORIZED_REQ(JWT_TOKEN, "0006", "User isn't Authorized to access this resource",
            "المستخدم غير مصرح له بالوصول إلى هذا المورد"),

    BASIC_AUTH_INVALID(INTERNAL_REQUEST, "0001", "Invalid Basic Authorization format",""),
    BASIC_AUTH_CREDENTIALS_INVALID(INTERNAL_REQUEST, "0002", "Invalid Basic Auth credentials(username/password)",""),
    ;
    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
}
