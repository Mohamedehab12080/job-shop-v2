package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.FollowService;
import com.jobshop.platform.user.api.service.UserProfileService;
import com.jobshop.platform.user.controller.config.SecurityAPIScopes;
import com.jobshop.platform.user.controller.generated.UserController;
import com.jobshop.platform.user.model.generated.FollowToggleVTO;
import com.jobshop.platform.user.model.generated.UpdateContactsRequest;
import com.jobshop.platform.user.model.generated.UpdateUserProfileRequest;
import com.jobshop.platform.user.model.generated.UserProfileVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {
    private final UserProfileService userProfileService;
    private final FollowService followService;

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<UserProfileVTO> _getCurrentUser() {
        return ResponseEntity.ok(userProfileService.getCurrentUserProfile());
    }

    @Override
    @Secured({SecurityAPIScopes.SC_UPDATE_CONTACTS})
    public ResponseEntity<UserProfileVTO> _updateCurrentUser(UpdateUserProfileRequest request) {
        return ResponseEntity.ok(userProfileService.updateCurrentUserProfile(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<UserProfileVTO> _getUserById(Long userId) {
        return ResponseEntity.ok(userProfileService.getUserProfile(userId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> _searchUsers(String query, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 20;
        return ResponseEntity.ok(userProfileService.searchUsers(query, safePage, safeSize));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_UPDATE_CONTACTS})
    public ResponseEntity<UserProfileVTO> _updateContacts(UpdateContactsRequest request) {
        return ResponseEntity.ok(userProfileService.updateContacts(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_FOLLOW_USER})
    public ResponseEntity<FollowToggleVTO> _toggleFollow(Long userId) {
        return ResponseEntity.ok(followService.toggleFollow(userId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> _getFollowers(Long userId) {
        return ResponseEntity.ok(followService.getFollowers(userId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SELF})
    public ResponseEntity<List<UserProfileVTO>> _getFollowings(Long userId) {
        return ResponseEntity.ok(followService.getFollowings(userId));
    }
}
