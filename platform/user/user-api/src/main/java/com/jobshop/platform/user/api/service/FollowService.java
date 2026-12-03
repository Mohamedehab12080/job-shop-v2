package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.dto.FollowToggleVTO;
import com.jobshop.platform.user.model.dto.UserProfileVTO;

import java.util.List;

public interface FollowService {
    FollowToggleVTO toggleFollow(Long targetUserId);

    List<UserProfileVTO> getFollowers(Long userId);

    List<UserProfileVTO> getFollowings(Long userId);
}
