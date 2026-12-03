package com.jobshop.platform.user.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRoleType {
    ROLE_ADMIN(1, "Company Admin", "مدير الشركة"),
    ROLE_EMPLOYER(2, "Employer", "صاحب عمل"),
    ROLE_JOB_SEEKER(3, "Job Seeker", "باحث عن عمل");

    private final int roleId;
    private final String titleEn;
    private final String titleAr;
}
