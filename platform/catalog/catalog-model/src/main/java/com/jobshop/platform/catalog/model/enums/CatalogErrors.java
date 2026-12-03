package com.jobshop.platform.catalog.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.catalog.model.enums.CatalogDomains.FIELD;
import static com.jobshop.platform.catalog.model.enums.CatalogDomains.JOB_TEMPLATE;
import static com.jobshop.platform.catalog.model.enums.CatalogDomains.QUALIFICATION;
import static com.jobshop.platform.catalog.model.enums.CatalogDomains.SKILL;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CatalogErrors implements Errors {
    SKILL_NOT_FOUND(SKILL, "0001", "Skill {0} not found", "المهارة غير موجودة {0}", 404),
    SKILL_ALREADY_EXISTS(SKILL, "0002", "Skill ''{0}'' already exists", "المهارة موجودة بالفعل ''{0}''", 409),
    QUALIFICATION_NOT_FOUND(QUALIFICATION, "0001", "Qualification {0} not found", "المؤهل غير موجود {0}", 404),
    QUALIFICATION_ALREADY_EXISTS(QUALIFICATION, "0002", "Qualification ''{0}'' already exists", "المؤهل موجود بالفعل ''{0}''", 409),
    FIELD_NOT_FOUND(FIELD, "0001", "Technical field {0} not found", "المجال التقني غير موجود {0}", 404),
    FIELD_ALREADY_EXISTS(FIELD, "0002", "Technical field ''{0}'' already exists", "المجال التقني موجود بالفعل ''{0}''", 409),
    JOB_TEMPLATE_NOT_FOUND(JOB_TEMPLATE, "0001", "Job template {0} not found", "قالب الوظيفة غير موجود {0}", 404),
    JOB_TEMPLATE_ALREADY_EXISTS(JOB_TEMPLATE, "0002", "Job template ''{0}'' already exists", "قالب الوظيفة موجود بالفعل ''{0}''", 409);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
