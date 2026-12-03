package com.jobshop.lib.service.context.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jobshop.lib.service.context.model.entity.SCEvent;

@Repository
public interface EventJPARepository extends JpaRepository<SCEvent, Integer> {
}