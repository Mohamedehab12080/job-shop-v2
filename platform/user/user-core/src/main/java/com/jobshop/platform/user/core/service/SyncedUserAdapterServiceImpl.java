package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserErrors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;

@Service
@RequiredArgsConstructor
public class SyncedUserAdapterServiceImpl implements SyncedUserAdapterService {
    private final RequestContext requestContext;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public SyncedUser getCurrentUser() {
        Long userId = getCurrentUserId();
        return userId == null ? null : getUserById(userId);
    }

    @Override
    public Long getCurrentUserId() {
        return requestContext.get(USER_ID, Long.class);
    }

    @Override
    @Transactional(readOnly = true)
    public SyncedUser getUserById(Long userId) {
        User user = userRepository.selectById(userId)
                .orElseThrow(() -> new BusinessException(UserErrors.USER_NOT_FOUND, userId));
        return SyncedUser.builder()
                .id(user.getId())
                .firstName(user.getFirstName() != null ? user.getFirstName() : user.getUserName())
                .lastName(user.getLastName())
                .build();
    }
}
