package com.jobshop.platform.matching.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AiSyncOutboxSearchFilter extends SearchFilter<AiSyncOutboxSearchFilter.OrderByAttributes> {

    private Long postId;
    private String eventType;
    private String syncStatus;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        CREATED_ON("item.createdOn", false),
        SYNCED_ON("item.syncedOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
