package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.Field;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FieldJPARepository extends JpaRepository<Field, Long> {
    Optional<Field> findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(String titleEn);
}
