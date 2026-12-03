package com.jobshop.lib.user.adapter.mock.core.service;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.lib.user.adapter.mock.model.data.MockUser;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;


@Service
@AllArgsConstructor
public class MockSyncedUserAdapterService implements SyncedUserAdapterService {
    private final RequestContext context;

    @Override
    public SyncedUser getCurrentUser() {
        Long userId = context.get(USER_ID, Long.class);
        return userId == null ? null : MockUsers.findById(userId).map(this::toSyncedUser).orElse(null);
    }

    @Override
    public Long getCurrentUserId() {
        return context.get(USER_ID, Long.class);
    }

    @Override
    public SyncedUser getUserById(Long userId) {
        return MockUsers.findById(userId).map(this::toSyncedUser)
                .orElseThrow(() -> new IllegalArgumentException("Mock user not found: " + userId));
    }

    private SyncedUser toSyncedUser(MockUser user) {
        return SyncedUser.builder().id(user.getId()).firstName(user.getFirstName())
                .lastName(user.getLastName()).build();
    }
}
