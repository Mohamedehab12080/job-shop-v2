package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.generated.FollowToggleVTO;
import com.jobshop.platform.user.model.generated.UserProfileVTO;

import java.util.List;

public interface FollowService {
    FollowToggleVTO toggleFollow(Long targetUserId);

    List<UserProfileVTO> getFollowers(Long userId);

    List<UserProfileVTO> getFollowings(Long userId);
}
