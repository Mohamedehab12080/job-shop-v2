package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.user.api.repository.FollowRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.api.service.UserProfileService;
import com.jobshop.platform.user.core.mapper.UserMapper;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserErrors;
import com.jobshop.platform.user.model.filter.UserSearchFilter;
import com.jobshop.platform.user.model.generated.UpdateContactsRequest;
import com.jobshop.platform.user.model.generated.UpdateUserProfileRequest;
import com.jobshop.platform.user.model.generated.UserProfileVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@LogClass
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {
    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final UserAccountService userAccountService;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public UserProfileVTO getCurrentUserProfile() {
        Long currentUserId = syncedUserAdapterService.getCurrentUserId();
        User currentUser = getUserValidated(currentUserId);
        return enrich(currentUser, currentUserId);
    }

    @Override
    @Transactional
    public UserProfileVTO updateCurrentUserProfile(UpdateUserProfileRequest request) {
        Long currentUserId = syncedUserAdapterService.getCurrentUserId();
        User updated = userAccountService.updateUserAccount(
                currentUserId,
                request.getUserName(),
                request.getFirstName(),
                request.getLastName(),
                request.getAddress(),
                request.getGender(),
                request.getPicture(),
                request.getContacts()
        );
        return enrich(updated, currentUserId);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileVTO getUserProfile(Long userId) {
        Long currentUserId = syncedUserAdapterService.getCurrentUserId();
        User target = getUserValidated(userId);
        return enrich(target, currentUserId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileVTO> searchUsers(String query, int page, int size) {
        Long currentUserId = syncedUserAdapterService.getCurrentUserId();
        UserSearchFilter filter = UserSearchFilter.builder()
                .query(query)
                .isDeleted(false)
                .pagination(PaginationInfo.builder().pageNum(Math.max(0, page)).pageSize(Math.min(Math.max(1, size), 50)).build())
                .build();
        return userRepository.selectAllByFilters(filter).stream()
                .map(user -> enrich(user, currentUserId))
                .toList();
    }

    @Override
    @Transactional
    public UserProfileVTO updateContacts(UpdateContactsRequest request) {
        Long currentUserId = syncedUserAdapterService.getCurrentUserId();
        User user = getUserValidated(currentUserId);
        List<String> cleanedContacts = request.getContacts().stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .toList();
        user.getContacts().clear();
        user.getContacts().addAll(cleanedContacts);
        User updated = userRepository.update(user);
        return enrich(updated, currentUserId);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserValidated(Long userId) {
        if (userId == null) {
            throw new BusinessException(UserErrors.USER_NOT_FOUND, "null");
        }
        return userRepository.selectById(userId)
                .orElseThrow(() -> new BusinessException(UserErrors.USER_NOT_FOUND, userId));
    }

    UserProfileVTO enrich(User user, Long callerUserId) {
        UserProfileVTO vto = userMapper.toProfileVTO(user);
        boolean isSelf = callerUserId != null && callerUserId.equals(user.getId());
        vto.setReqUser(isSelf);
        vto.setFollowed(!isSelf && callerUserId != null
                && followRepository.existsByFollowerAndFollowing(callerUserId, user.getId()));
        vto.setFollowersCount(followRepository.countFollowers(user.getId()));
        vto.setFollowingsCount(followRepository.countFollowings(user.getId()));
        return vto;
    }
}
