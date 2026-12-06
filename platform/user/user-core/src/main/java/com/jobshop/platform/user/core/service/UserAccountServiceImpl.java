package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.security.api.service.SecurityService;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.enums.UserErrors;
import com.jobshop.platform.user.model.enums.UserRoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@LogClass
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final LocationService locationService;
    private final SecurityService securityService;

    @Override
    @Transactional
    public User provisionUser(
            String userName,
            String email,
            String rawPassword,
            UserRoleType role,
            String address,
            List<String> contacts
    ) {
        String normalizedEmail = email.trim().toLowerCase();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new BusinessException(UserErrors.EMAIL_ALREADY_REGISTERED, normalizedEmail);
        }
        locationService.ensureLocationExists(address);
        UsrRole roleEntity = roleRepository.selectById(role.getRoleId())
                .orElseThrow(() -> new IllegalStateException("Seeded role missing: " + role));

        String trimmedName = userName.trim();
        User user = User.builder()
                .email(normalizedEmail)
                .userName(trimmedName)
                .firstName(trimmedName)
                .passwordHash(securityService.encryptPassword(rawPassword))
                .role(role)
                .roleEntity(roleEntity)
                .address(address != null && !address.isBlank() ? address.trim() : null)
                .contacts(cleanContacts(contacts))
                .isEnabled(true)
                .build();
        return userRepository.insert(user);
    }

    @Override
    @Transactional
    public User updateUserAccount(
            Long userId,
            String userName,
            String address,
            String picture,
            List<String> contacts
    ) {
        return updateUserAccount(userId, userName, null, null, address, null, picture, contacts);
    }

    @Override
    @Transactional
    public User updateUserAccount(
            Long userId,
            String userName,
            String firstName,
            String lastName,
            String address,
            String gender,
            String picture,
            List<String> contacts
    ) {
        User user = getUserValidated(userId);
        if (userName != null && !userName.isBlank()) {
            user.setUserName(userName.trim());
        }
        if (firstName != null) {
            String trimmed = firstName.trim();
            if (!trimmed.isEmpty()) {
                user.setFirstName(trimmed);
            }
        }
        if (lastName != null) {
            String trimmed = lastName.trim();
            user.setLastName(trimmed.isEmpty() ? null : trimmed);
        }
        if (address != null) {
            String trimmedAddress = address.trim();
            user.setAddress(trimmedAddress.isEmpty() ? null : trimmedAddress);
            if (!trimmedAddress.isEmpty()) {
                locationService.ensureLocationExists(trimmedAddress);
            }
        }
        if (gender != null && !gender.isBlank()) {
            user.setGender(gender.trim());
        }
        if (picture != null) {
            String trimmedPicture = picture.trim();
            if (!trimmedPicture.isEmpty()) {
                user.setPicture(trimmedPicture);
            }
        }
        if (contacts != null) {
            user.getContacts().clear();
            user.getContacts().addAll(cleanContacts(contacts));
        }
        return userRepository.update(user);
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

    @Override
    @Transactional
    public void softDeleteUser(Long userId) {
        User user = getUserValidated(userId);
        user.setIsEnabled(false);
        if (!Boolean.TRUE.equals(user.getSoftDeletion().getIsDeleted())) {
            user.getSoftDeletion().setIsDeleted(true);
        }
        userRepository.update(user);
    }

    private List<String> cleanContacts(List<String> contacts) {
        if (contacts == null || contacts.isEmpty()) {
            return new ArrayList<>();
        }
        return contacts.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
}
