package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.Qualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QualificationJPARepository extends JpaRepository<Qualification, Long> {
    Optional<Qualification> findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(String titleEn);
}
