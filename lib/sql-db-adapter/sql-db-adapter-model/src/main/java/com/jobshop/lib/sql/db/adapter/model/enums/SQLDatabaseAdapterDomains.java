package com.jobshop.lib.sql.db.adapter.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;
import com.jobshop.lib.common.model.interfaces.Domains;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum SQLDatabaseAdapterDomains implements Domains {
    QUERY_BUILDER(1201, null),
    DB_CONFIG(1202,null),
    ENTITY_INSTANCE(1203, null),
    ;

    private final Integer id;
    private final String destination;
}
