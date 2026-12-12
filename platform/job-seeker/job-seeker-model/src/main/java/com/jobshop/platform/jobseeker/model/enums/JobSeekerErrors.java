package com.jobshop.platform.jobseeker.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.jobseeker.model.enums.JobSeekerDomains.JOB_SEEKER;
import static com.jobshop.platform.jobseeker.model.enums.JobSeekerDomains.JOB_SEEKER_CV;
import static com.jobshop.platform.jobseeker.model.enums.JobSeekerDomains.JOB_SEEKER_SKILL;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum JobSeekerErrors implements Errors {
    JOB_SEEKER_NOT_FOUND(JOB_SEEKER, "0001", "Job seeker profile {0} not found", "ملف الباحث عن عمل غير موجود {0}", 404),
    SEEKER_SKILL_NOT_FOUND(JOB_SEEKER_SKILL, "0001", "Job seeker skill or qualification entry {0} not found", "المهارة أو المؤهل غير موجود {0}", 404),
    SEEKER_OWNERSHIP_DENIED(JOB_SEEKER_SKILL, "0002", "Caller does not own this job seeker resource", "لا تملك صلاحية تعديل هذا المورد", 403),
    INVALID_SKILL_LEVEL(JOB_SEEKER_SKILL, "0003", "Skill level must be an integer between 1 and 10, got: {0}", "يجب أن يكون مستوى المهارة رقمًا بين 1 و 10: {0}", 400),
    CV_NOT_FOUND(JOB_SEEKER_CV, "0001", "CV file {0} not found", "السيرة الذاتية غير موجودة {0}", 404),
    CV_INVALID_INPUT(JOB_SEEKER_CV, "0002", "Invalid CV payload: {0}", "بيانات السيرة الذاتية غير صالحة: {0}", 400);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
