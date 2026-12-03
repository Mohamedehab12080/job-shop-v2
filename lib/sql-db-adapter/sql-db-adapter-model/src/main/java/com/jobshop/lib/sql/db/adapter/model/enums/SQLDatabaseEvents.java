package com.jobshop.lib.sql.db.adapter.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum SQLDatabaseEvents {
    BEFORE_INSERT("Create"),
    BEFORE_UPDATE("Update"),
    ;

    private final String operation;
}
