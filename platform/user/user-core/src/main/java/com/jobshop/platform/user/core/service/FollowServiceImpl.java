package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.user.api.repository.FollowRepository;
import com.jobshop.platform.user.api.service.FollowService;
import com.jobshop.platform.user.api.service.UserProfileService;
import com.jobshop.platform.user.model.entity.Follow;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserErrors;
import com.jobshop.platform.user.model.generated.FollowToggleVTO;
import com.jobshop.platform.user.model.generated.UserProfileVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@LogClass
@RequiredArgsConstructor
public class FollowServiceImpl implements FollowService {
    private final FollowRepository followRepository;
    private final UserProfileService userProfileService;
    private final UserProfileServiceImpl userProfileEnricher;
    private final SyncedUserAdapterService syncedUserAdapterService;

    @Override
    @Transactional
    public FollowToggleVTO toggleFollow(Long targetUserId) {
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        if (callerId != null && callerId.equals(targetUserId)) {
            throw new BusinessException(UserErrors.CANNOT_FOLLOW_SELF);
        }

        User caller = userProfileService.getUserValidated(callerId);
        User target = userProfileService.getUserValidated(targetUserId);

        Optional<Follow> existing = followRepository.selectByFollowerAndFollowing(caller.getId(), target.getId());
        boolean followed;
        if (existing.isPresent()) {
            followRepository.delete(existing.get());
            followed = false;
        } else {
            followRepository.insert(Follow.builder()
                    .follower(caller)
                    .following(target)
                    .build());
            followed = true;
        }

        long followersCount = followRepository.countFollowers(target.getId());
        UserProfileVTO targetProfile = userProfileEnricher.enrich(target, caller.getId());
        return FollowToggleVTO.builder()
                .targetUserId(target.getId())
                .followed(followed)
                .followersCount(followersCount)
                .targetUser(targetProfile)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileVTO> getFollowers(Long userId) {
        userProfileService.getUserValidated(userId);
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        return followRepository.selectFollowers(userId).stream()
                .map(user -> userProfileEnricher.enrich(user, callerId))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileVTO> getFollowings(Long userId) {
        userProfileService.getUserValidated(userId);
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        return followRepository.selectFollowings(userId).stream()
                .map(user -> userProfileEnricher.enrich(user, callerId))
                .toList();
    }
}
