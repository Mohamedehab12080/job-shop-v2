package com.jobshop.platform.post.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.post.model.enums.PostDomains.POST;
import static com.jobshop.platform.post.model.enums.PostDomains.POST_SEARCH;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PostErrors implements Errors {
    POST_NOT_FOUND(POST, "0001", "Job post {0} not found", "إعلان الوظيفة غير موجود {0}", 404),
    POST_OWNERSHIP_DENIED(POST, "0002", "Caller does not own job post {0}", "لا تملك صلاحية تعديل إعلان الوظيفة {0}", 403),
    EMPLOYER_FIELD_NOT_ASSIGNED(POST, "0003", "Employer is not assigned to company field {0}", "مسؤول التوظيف غير مخول للمجال {0}", 400),
    INVALID_SEARCH_DATE(POST_SEARCH, "0001", "Invalid createdDate format '{0}', expected yyyy-MM-dd", "تنسيق التاريخ غير صالح '{0}'", 400);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
