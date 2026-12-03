package com.jobshop.platform.application.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.application.model.enums.ApplicationDomains.APPLICATION;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationErrors implements Errors {
    APPLICATION_NOT_FOUND(APPLICATION, "0001", "Application {0} not found", "طلب التوظيف غير موجود {0}", 404),
    ELIGIBILITY_THRESHOLD_NOT_MET(APPLICATION, "0002", "Match score {0}% is below required {1}% for post {2}", "نسبة المطابقة {0}% أقل من الحد الأدنى المطلوب {1}% للوظيفة {2}", 422),
    DUPLICATE_APPLICATION(APPLICATION, "0003", "Job Seeker already applied to post {0}", "لقد تقدمت بالفعل لهذه الوظيفة {0}", 409),
    APPLICATION_OWNERSHIP_DENIED(APPLICATION, "0004", "Caller is not authorized to access or decide application {0}", "غير مصرح لك بالوصول إلى هذا الطلب {0}", 403),
    INVALID_APPLICATION_TRANSITION(APPLICATION, "0005", "Application {0} cannot transition from {1} to {2}", "لا يمكن تغيير حالة الطلب {0} من {1} إلى {2}", 409);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
