package com.jobshop.platform.file.repository.jpa;

import com.jobshop.platform.file.model.entity.FlFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileJPARepository extends JpaRepository<FlFile, Long> {
    Optional<FlFile> findByFid(String fid);
}
