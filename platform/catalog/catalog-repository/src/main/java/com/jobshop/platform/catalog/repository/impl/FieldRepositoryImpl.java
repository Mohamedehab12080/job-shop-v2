package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.FieldRepository;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.filter.FieldSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.FieldJPARepository;
import com.jobshop.platform.catalog.repository.query.FieldQueryBuilder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class FieldRepositoryImpl extends AbstractCatalogRepositoryImpl<Field, FieldSearchFilter, FieldJPARepository>
        implements FieldRepository {

    private final FieldJPARepository jpaRepository;

    public FieldRepositoryImpl(FieldJPARepository jpaRepository, FieldQueryBuilder queryBuilder) {
        super(jpaRepository, queryBuilder);
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Field> selectByTitleEnIgnoreCase(String titleEn) {
        return jpaRepository.findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(titleEn);
    }
}
