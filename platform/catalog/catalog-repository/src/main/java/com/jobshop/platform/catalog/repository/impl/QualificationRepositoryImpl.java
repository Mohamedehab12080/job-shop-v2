package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.QualificationRepository;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.filter.QualificationSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.QualificationJPARepository;
import com.jobshop.platform.catalog.repository.query.QualificationQueryBuilder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class QualificationRepositoryImpl
        extends AbstractCatalogRepositoryImpl<Qualification, QualificationSearchFilter, QualificationJPARepository>
        implements QualificationRepository {

    private final QualificationJPARepository jpaRepository;

    public QualificationRepositoryImpl(QualificationJPARepository jpaRepository, QualificationQueryBuilder queryBuilder) {
        super(jpaRepository, queryBuilder);
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Qualification> selectByTitleEnIgnoreCase(String titleEn) {
        return jpaRepository.findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(titleEn);
    }
}
