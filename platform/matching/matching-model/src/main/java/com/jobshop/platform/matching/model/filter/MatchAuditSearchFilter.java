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
public class MatchAuditSearchFilter extends SearchFilter<MatchAuditSearchFilter.OrderByAttributes> {

    private Long jobSeekerId;
    private Long postId;
    private Boolean eligible;
    private Integer minPercentage;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        MATCH_PERCENTAGE("item.matchPercentage", false),
        CREATED_ON("item.createdOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
