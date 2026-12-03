package com.jobshop.lib.user.adapter.mock.core.service;

import com.jobshop.lib.user.adapter.mock.model.data.MockUser;

import java.util.List;
import java.util.Optional;

public final class MockUsers {
    public static class Usernames {
        public static final String SUPER_ADMIN = "super.admin";
        public static final String REQUEST_EMPLOYEE = "request.employee";
    }

    public static class Roles {
        public static final Integer SUPER_ADMIN = 1;
        public static final Integer REQUEST_EMPLOYEE = 4;
    }

    public static final List<MockUser> USERS = List.of(
            MockUser.builder().id(1L).username(Usernames.SUPER_ADMIN).firstName("Super")
                    .lastName("Admin").roleIds(List.of(Roles.SUPER_ADMIN)).build(),
            MockUser.builder().id(7L).username(Usernames.REQUEST_EMPLOYEE).firstName("Store")
                    .lastName("Request Employee").roleIds(List.of(Roles.REQUEST_EMPLOYEE)).build()
    );

    public static Optional<MockUser> findById(Long id) {
        return USERS.stream().filter(user -> user.getId().equals(id)).findFirst();
    }

    public static Optional<MockUser> findByUsername(String username) {
        return USERS.stream().filter(user -> user.getUsername().equals(username)).findFirst();
    }
}
