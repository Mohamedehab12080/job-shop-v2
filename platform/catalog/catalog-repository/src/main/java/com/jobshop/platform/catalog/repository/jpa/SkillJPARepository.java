package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillJPARepository extends JpaRepository<Skill, Long> {
}
