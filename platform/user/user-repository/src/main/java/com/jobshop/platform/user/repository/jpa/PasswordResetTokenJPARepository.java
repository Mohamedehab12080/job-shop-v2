package com.jobshop.platform.user.repository.jpa;

import com.jobshop.platform.user.model.entity.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PasswordResetTokenJPARepository extends JpaRepository<PasswordResetToken, Long> {
}
