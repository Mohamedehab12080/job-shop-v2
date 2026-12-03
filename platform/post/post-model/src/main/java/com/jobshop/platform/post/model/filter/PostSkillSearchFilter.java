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
public class PostSkillSearchFilter extends SearchFilter<PostSkillSearchFilter.OrderByAttributes> {

    private Long postId;
    private Collection<Long> postIds;
    private Long skillId;
    private String skillName;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        SKILL_NAME("item.skillName", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
