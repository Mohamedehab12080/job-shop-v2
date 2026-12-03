package com.jobshop.platform.company.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.company.model.enums.CompanyDomains.COMPANY;
import static com.jobshop.platform.company.model.enums.CompanyDomains.COMPANY_FIELD;
import static com.jobshop.platform.company.model.enums.CompanyDomains.EMPLOYER;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CompanyErrors implements Errors {
    COMPANY_NOT_FOUND(COMPANY, "0001", "Company {0} not found", "الشركة غير موجودة {0}", 404),
    COMPANY_NAME_ALREADY_EXISTS(COMPANY, "0002", "Company name ''{0}'' already exists", "اسم الشركة موجود بالفعل ''{0}''", 409),
    COMPANY_ACCESS_DENIED(COMPANY, "0003", "Access denied for company resource {0}", "غير مصرح بالوصول إلى مورد الشركة {0}", 403),
    COMPANY_FIELD_NOT_FOUND(COMPANY_FIELD, "0001", "Company field {0} not found", "مجال الشركة غير موجود {0}", 404),
    COMPANY_FIELD_ALREADY_ASSIGNED(COMPANY_FIELD, "0002", "Field {0} is already assigned to company", "المجال {0} مضاف بالفعل للشركة", 409),
    EMPLOYER_NOT_FOUND(EMPLOYER, "0001", "Employer {0} not found", "مسؤول التوظيف غير موجود {0}", 404),
    EMPLOYER_FIELD_UNAUTHORIZED(EMPLOYER, "0002", "Employer is not authorized for company field {0}", "مسؤول التوظيف غير مخول للمجال {0}", 400);

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
    private final int httpStatusCode;
}
