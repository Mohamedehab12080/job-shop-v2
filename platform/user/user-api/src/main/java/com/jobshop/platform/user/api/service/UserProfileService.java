package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.generated.UpdateContactsRequest;
import com.jobshop.platform.user.model.generated.UpdateUserProfileRequest;
import com.jobshop.platform.user.model.generated.UserProfileVTO;

import java.util.List;

public interface UserProfileService {
    UserProfileVTO getCurrentUserProfile();

    UserProfileVTO updateCurrentUserProfile(UpdateUserProfileRequest request);

    UserProfileVTO getUserProfile(Long userId);

    List<UserProfileVTO> searchUsers(String query, int page, int size);

    UserProfileVTO updateContacts(UpdateContactsRequest request);

    User getUserValidated(Long userId);
}
