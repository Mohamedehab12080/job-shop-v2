package com.jobshop.platform.user.repository.jpa;

import com.jobshop.platform.user.model.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationTokenJPARepository extends JpaRepository<VerificationToken, Long> {
}
