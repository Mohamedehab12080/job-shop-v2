package com.jobshop.platform.file.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.entity.FlFileVersion_;
import com.jobshop.platform.file.model.entity.FlFile_;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FileVersionQueryBuilder extends AbstractQueryBuilderV2<FlFileVersion, FileVersionSearchFilter> {

    public FileVersionQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(FileVersionSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getFileIds() != null && !filter.getFileIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fileIds")
                    .value(filter.getFileIds())
                    .condition(path(FlFileVersion_.FILE, FlFile_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getFidVersions() != null && !filter.getFidVersions().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fidVersions")
                    .value(filter.getFidVersions())
                    .condition(path(FlFileVersion_.FID_VERSION) + " IN :PH")
                    .build());
        }
        if (filter.getFids() != null && !filter.getFids().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fids")
                    .value(filter.getFids())
                    .condition(path(FlFileVersion_.FILE, FlFile_.FID) + " IN :PH")
                    .build());
        }
        if (filter.getLanguage() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("language")
                    .value(filter.getLanguage())
                    .condition(path(FlFileVersion_.FILE, FlFile_.LANGUAGE) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
