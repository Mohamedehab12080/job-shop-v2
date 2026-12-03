package com.jobshop.platform.file.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.entity.FlDomainConfig_;
import com.jobshop.platform.file.model.filter.FileDomainConfigSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FileDomainConfigQueryBuilder extends AbstractQueryBuilderV2<FlDomainConfig, FileDomainConfigSearchFilter> {

    public FileDomainConfigQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(FileDomainConfigSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getDomainId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("domainId")
                    .value(filter.getDomainId())
                    .condition(path(FlDomainConfig_.DOMAIN_ID) + " = :PH")
                    .build());
        }
        if (filter.getLabel() != null && !filter.getLabel().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("label")
                    .value(filter.getLabel().trim())
                    .condition(path(FlDomainConfig_.LABEL) + " = :PH")
                    .build());
        }
        if (filter.getBaseFolder() != null && !filter.getBaseFolder().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("baseFolder")
                    .value(filter.getBaseFolder().trim())
                    .condition(path(FlDomainConfig_.BASE_FOLDER) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
