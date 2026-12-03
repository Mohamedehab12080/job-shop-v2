package com.jobshop.platform.user.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.user.model.enums.UserDomains.*;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum UserErrors implements Errors {
    USER_NOT_FOUND(USER, "0001", 404, "User {0} not found", "المستخدم غير موجود {0}"),
    EMAIL_ALREADY_REGISTERED(USER, "0002", 409, "Email {0} is already registered", "البريد الإلكتروني {0} مسجل بالفعل"),
    INVALID_CREDENTIALS(AUTH, "0001", 401, "Invalid email or password", "البريد الإلكتروني أو كلمة المرور غير صحيحة"),
    INVALID_RESET_TOKEN(AUTH, "0002", 400, "Invalid or expired password reset token", "رمز إعادة تعيين كلمة المرور غير صالح أو منتهي الصلاحية"),
    ACCOUNT_DISABLED(AUTH, "0003", 403, "User account is disabled", "حساب المستخدم غير مفعل"),
    INVALID_VERIFICATION_TOKEN(AUTH, "0004", 400, "Invalid or expired verification token", "رمز التفعيل غير صالح أو منتهي الصلاحية"),
    CANNOT_FOLLOW_SELF(FOLLOW, "0001", 400, "User cannot follow themselves", "لا يمكن للمستخدم متابعة نفسه"),
    LOCATION_NOT_FOUND(LOCATION, "0001", 404, "Location {0} not found", "الموقع غير موجود {0}");

    private final Domains domain;
    private final String code;
    private final int httpStatusCode;
    private final String messageEn;
    private final String messageAr;
}
