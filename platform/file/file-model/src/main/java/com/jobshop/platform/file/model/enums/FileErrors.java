package com.jobshop.platform.file.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum FileErrors implements Errors {
    FILE_NOT_FOUND(FileDomains.FILE, "0001", 404, "File {0} not found", "الملف غير موجود {0}"),
    NOT_ALLOWED_EXTENSION(FileDomains.FILE, "0002", 400, "File extension is not allowed", "امتداد الملف غير مسموح به"),
    EXCEED_MAX_SIZE(FileDomains.FILE, "0003", 400, "File size exceeds the maximum allowed limit", "حجم الملف يتجاوز الحد الأقصى المسموح به"),
    FILE_UPLOAD_FAILED(FileDomains.FILE, "0005", 500, "File upload failed: {0}", "تعذر رفع الملف: {0}"),
    FILE_VERSION_NOT_FOUND(FileDomains.FILE, "0007", 404, "File version {0} not found", "إصدار الملف غير موجود {0}"),
    COUNTER_NOT_FOUND(FileDomains.FILE, "0008", 500, "File counter {0} not found", "عداد الملفات غير موجود {0}"),
    FILE_DELETE_FAILED(FileDomains.FILE, "0009", 500, "File delete failed for {0}", "فشل حذف الملف {0}"),
    FILE_ALREADY_USED(FileDomains.FILE, "0010", 409, "File {0} is already linked to another entity", "الملف {0} مرتبط بالفعل بكيان آخر"),
    FIDS_NOT_FOUND(FileDomains.FILE, "0011", 404, "Files not found for FIDs {0}", "لم يتم العثور على الملفات للمعرفات {0}"),
    INVALID_FID(FileDomains.FILE, "0012", 400, "Invalid FID: {0}", "معرف الملف غير صالح: {0}");

    private final Domains domain;
    private final String code;
    private final int httpStatusCode;
    private final String messageEn;
    private final String messageAr;
}
