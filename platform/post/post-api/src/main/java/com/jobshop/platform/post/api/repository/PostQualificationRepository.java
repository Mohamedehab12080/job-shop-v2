package com.jobshop.platform.post.api.repository;

import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.filter.PostQualificationSearchFilter;

import java.util.Collection;
import java.util.List;

public interface PostQualificationRepository {
    List<PostQualification> replaceForPost(Long postId, List<PostQualification> qualifications);

    List<PostQualification> selectByPostId(Long postId);

    List<PostQualification> selectByPostIds(Collection<Long> postIds);

    List<PostQualification> selectAllByFilters(PostQualificationSearchFilter filter);

    Long countAllByFilters(PostQualificationSearchFilter filter);
}
