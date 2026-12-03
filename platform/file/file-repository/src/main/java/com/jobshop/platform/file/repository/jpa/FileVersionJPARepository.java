package com.jobshop.platform.file.repository.jpa;

import com.jobshop.platform.file.model.entity.FlFileVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileVersionJPARepository extends JpaRepository<FlFileVersion, Long> {
}
