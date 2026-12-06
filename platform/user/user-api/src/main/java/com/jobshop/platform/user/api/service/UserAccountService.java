package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserRoleType;

import java.util.List;

/**
 * Cross-module user lifecycle contract for provisioning, updating, and deactivating accounts
 * (e.g. Employer accounts provisioned by a Company Administrator).
 */
public interface UserAccountService {
    User provisionUser(
            String userName,
            String email,
            String rawPassword,
            UserRoleType role,
            String address,
            List<String> contacts
    );

    User updateUserAccount(
            Long userId,
            String userName,
            String address,
            String picture,
            List<String> contacts
    );

    User updateUserAccount(
            Long userId,
            String userName,
            String firstName,
            String lastName,
            String address,
            String gender,
            String picture,
            List<String> contacts
    );

    User getUserValidated(Long userId);

    void softDeleteUser(Long userId);
}
