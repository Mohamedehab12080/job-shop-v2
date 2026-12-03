package com.jobshop.lib.sql.db.adapter.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;

import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterDomains.DB_CONFIG;
import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterDomains.QUERY_BUILDER;
import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterDomains.ENTITY_INSTANCE;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum SQLDatabaseAdapterErrors implements Errors {
    UN_SUPPORTED_ORDER_BY_ATTR(QUERY_BUILDER, "0001", "Order by: {0} attribute is not supported",""),
    INVALID_SORTING_PROVIDED(QUERY_BUILDER, "0002", "Invalid sorting provided, Both 'orderBy' and 'orderDir' must be provided together",""),
    UNIQUE_CONSTRAINT_VIOLATION(DB_CONFIG, "0001", "Failed to {0} ''{1}'', due to {2} already exists","بسبب انتهاك القيد الفريد، فشلت عملية {0} لـ '{1}'، حيث أن {2} موجود مسبقاً"),
    FIELD_NOT_UPDATABLE(DB_CONFIG, "0002", "Failed to Update ''{0}'', due to ''{1}'' aren''t updatable attributes","فشلت عملية التحديث لـ '{0}'، لأن '{1}' ليست سمات قابلة للتحديث"),
    ALREADY_ACTIVATED(ENTITY_INSTANCE, "0001", "The record is already activated", "السجل مفعل بالفعل"),
    ALREADY_DEACTIVATED(ENTITY_INSTANCE, "0002", "The record is already deactivated", "السجل غير مفعل بالفعل"),
    ALREADY_DELETED(ENTITY_INSTANCE, "0003", "The record is already deleted", "السجل محذوف بالفعل"),
    ALREADY_NOT_DELETED(ENTITY_INSTANCE, "0004", "The record is not deleted", "السجل غير محذوف"),
    ;

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
}
