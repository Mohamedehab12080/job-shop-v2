package com.jobshop.platform.file.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit_;
import com.jobshop.platform.file.model.entity.FlDomainConfig_;
import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.entity.FlFile_;
import com.jobshop.platform.file.model.filter.FileSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FileQueryBuilder extends AbstractQueryBuilderV2<FlFile, FileSearchFilter> {

    public FileQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(FileSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getDomainId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("domainId")
                    .value(filter.getDomainId())
                    .condition(path(FlFile_.DOMAIN, FlDomainConfig_.DOMAIN_ID) + " = :PH")
                    .build());
        }
        if (filter.getEntityId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("entityId")
                    .value(filter.getEntityId())
                    .condition(path(FlFile_.ENTITY_ID) + " = :PH")
                    .build());
        }
        if (Boolean.TRUE.equals(filter.getIsEntityIdIsNull())) {
            conditions.add(QBCondition.builder()
                    .condition(path(FlFile_.ENTITY_ID) + " IS NULL")
                    .build());
        }
        if (filter.getFids() != null && !filter.getFids().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fids")
                    .value(filter.getFids())
                    .condition(path(FlFile_.FID) + " IN :PH")
                    .build());
        }
        if (filter.getCreatedBefore() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("createdBefore")
                    .value(filter.getCreatedBefore())
                    .condition(path(FlFile_.CREATION, CreationAudit_.CREATED_ON) + " <= :PH")
                    .build());
        }
        return conditions;
    }

    @Override
    public void setParameters(TypedQuery<?> query, List<QBCondition> conditions) {
        super.setParameters(query, conditions.stream()
                .filter(condition -> condition.getPlaceHolder() != null)
                .toList());
    }
}
