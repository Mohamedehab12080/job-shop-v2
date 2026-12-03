package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface PostJPARepository extends JpaRepository<Post, Long> {
    Optional<Post> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    List<Post> findByIdInAndSoftDeletionIsDeletedFalse(Collection<Long> ids);

    List<Post> findByCompanyAdminIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(Long companyAdminId);

    List<Post> findByEmployerIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(Long employerId);
}
