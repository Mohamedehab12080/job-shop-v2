package com.jobshop.lib.rest.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;

import static com.jobshop.lib.rest.model.enums.RESTDomains.REST;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum RESTErrors implements Errors {
    INTERNAL_SERVER_ERROR(REST, "0001", "Internal Server Error",""),
    // 0002 and 0003 (UN_AUTHENTICATED_REQ, UN_AUTHORIZED_REQ) moved to SecurityErrors; the numbers are not reused
    INVALID_REQUEST(REST, "0004", "Invalid Request received",""),
    NOT_FOUND(REST, "0005", "The requested resource was not found", "المورد المطلوب غير موجود"),
    METHOD_NOT_ALLOWED(REST, "0006", "The request method is not supported for this resource",
            "طريقة الطلب غير مدعومة لهذا المورد"),
    UNSUPPORTED_MEDIA_TYPE(REST, "0007", "The request content type is not supported", "نوع محتوى الطلب غير مدعوم"),
    ;
    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
}
