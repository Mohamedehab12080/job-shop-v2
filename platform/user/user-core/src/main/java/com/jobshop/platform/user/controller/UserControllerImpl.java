package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.FollowService;
import com.jobshop.platform.user.api.service.UserProfileService;
import com.jobshop.platform.user.controller.config.SecurityAPIScopes;
import com.jobshop.platform.user.model.dto.FollowToggleVTO;
import com.jobshop.platform.user.model.dto.UpdateContactsRequest;
import com.jobshop.platform.user.model.dto.UserProfileVTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserControllerImpl {
    private final UserProfileService userProfileService;
    private final FollowService followService;

    @GetMapping("/me")
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<UserProfileVTO> getCurrentUser() {
        return ResponseEntity.ok(userProfileService.getCurrentUserProfile());
    }

    @GetMapping("/{userId}")
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<UserProfileVTO> getUserById(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(userProfileService.getUserProfile(userId));
    }

    @GetMapping
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> searchUsers(
            @RequestParam(name = "query", required = false, defaultValue = "") String query,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        return ResponseEntity.ok(userProfileService.searchUsers(query, page, size));
    }

    @PutMapping("/me/contacts")
    @Secured({SecurityAPIScopes.SC_UPDATE_CONTACTS})
    public ResponseEntity<UserProfileVTO> updateContacts(@Valid @RequestBody UpdateContactsRequest request) {
        return ResponseEntity.ok(userProfileService.updateContacts(request));
    }

    @PutMapping("/{userId}/follow")
    @Secured({SecurityAPIScopes.SC_FOLLOW_USER})
    public ResponseEntity<FollowToggleVTO> toggleFollow(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(followService.toggleFollow(userId));
    }

    @GetMapping("/{userId}/followers")
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> getFollowers(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(followService.getFollowers(userId));
    }

    @GetMapping("/{userId}/followings")
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> getFollowings(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(followService.getFollowings(userId));
    }
}
