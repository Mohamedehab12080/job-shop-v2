package com.jobshop.platform.post.api.service;

import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.post.model.generated.PostSearchPageVTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostStatusVTO;
import com.jobshop.platform.post.model.generated.PostVTO;

import java.util.Collection;
import java.util.List;

public interface PostService {
    PostVTO createPost(PostDTO dto);

    PostVTO getPostById(Long postId);

    PostVTO updatePost(Long postId, PostDTO dto);

    PostStatusVTO deletePost(Long postId);

    PostSearchPageVTO searchPosts(PostSearchRequest request);

    List<PostVTO> getCompanyPosts(Long companyId);

    List<PostVTO> getEmployerPosts(Long employerId);

    Post getPostValidated(Long postId);

    List<PostVTO> getPostsByIds(Collection<Long> postIds);

    List<PostSkill> getPostSkills(Long postId);

    List<PostQualification> getPostQualifications(Long postId);

    void assertCallerOwnsPost(Long postId);
}
