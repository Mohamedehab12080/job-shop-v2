package com.jobshop.platform.post.controller;

import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.controller.config.SecurityAPIScopes;
import com.jobshop.platform.post.controller.generated.PostController;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.post.model.generated.PostSearchPageVTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostStatusVTO;
import com.jobshop.platform.post.model.generated.PostVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostControllerImpl implements PostController {

    private final PostService postService;

    @Override
    @Secured({SecurityAPIScopes.SC_CREATE_POST})
    public ResponseEntity<PostVTO> _createPost(PostDTO postDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(postDTO));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_POST})
    public ResponseEntity<PostVTO> _getPostById(Long postId) {
        return ResponseEntity.ok(postService.getPostById(postId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_POST})
    public ResponseEntity<PostVTO> _updatePost(Long postId, PostDTO postDTO) {
        return ResponseEntity.ok(postService.updatePost(postId, postDTO));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_POST})
    public ResponseEntity<PostStatusVTO> _deletePost(Long postId) {
        return ResponseEntity.ok(postService.deletePost(postId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_POST})
    public ResponseEntity<PostSearchPageVTO> _searchPosts(PostSearchRequest postSearchRequest) {
        return ResponseEntity.ok(postService.searchPosts(postSearchRequest));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_POST})
    public ResponseEntity<List<PostVTO>> _getCompanyPosts(Long companyId) {
        return ResponseEntity.ok(postService.getCompanyPosts(companyId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_POST})
    public ResponseEntity<List<PostVTO>> _getEmployerPosts(Long employerId) {
        return ResponseEntity.ok(postService.getEmployerPosts(employerId));
    }
}
