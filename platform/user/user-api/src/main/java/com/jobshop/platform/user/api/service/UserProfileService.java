package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.dto.UpdateContactsRequest;
import com.jobshop.platform.user.model.dto.UserProfileVTO;
import com.jobshop.platform.user.model.entity.User;

import java.util.List;

public interface UserProfileService {
    UserProfileVTO getCurrentUserProfile();

    UserProfileVTO getUserProfile(Long userId);

    List<UserProfileVTO> searchUsers(String query, int page, int size);

    UserProfileVTO updateContacts(UpdateContactsRequest request);

    User getUserValidated(Long userId);
}
