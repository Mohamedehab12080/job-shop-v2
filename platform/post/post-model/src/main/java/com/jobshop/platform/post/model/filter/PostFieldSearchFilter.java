package com.jobshop.platform.post.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

import java.util.Collection;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PostFieldSearchFilter extends SearchFilter<PostFieldSearchFilter.OrderByAttributes> {

    private Long postId;
    private Collection<Long> postIds;
    private Long companyFieldId;
    private Long fieldId;
    private Long jobTemplateId;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        FIELD_ID("item.fieldId", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
