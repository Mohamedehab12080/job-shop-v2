package com.jobshop.lib.security.mock.service;

import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.model.exception.AuthorizationException;
import com.jobshop.lib.user.adapter.mock.core.service.MockUsers;
import com.jobshop.lib.user.adapter.mock.model.data.MockUser;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.jobshop.lib.security.model.enums.SecurityErrors.USER_NOT_FOUND;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.ROLES_IDS;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;


// The bearer token is the mock user's username (e.g. "Authorization: Bearer super.admin"),
// so no signed JWT is needed and the claims are read from the MockUsers instead
@Primary
@Service
public class MockJWTService implements JWTService {

    @Override
    public String generateToken(String username, Map<String, Object> claims) {
        return username;
    }

    @Override
    public String extractUserName(String token) {
        return getUser(token).getUsername();
    }

    @Override
    public List<Integer> extractRoleIds(String token) {
        return getUser(token).getRoleIds();
    }

    @Override
    public Object extractClaim(String token, String key) {
        MockUser user = getUser(token);

        // The authentication filter reads the USER_ID claim as an Integer, as a real JWT deserializes it
        if (USER_ID.label().equals(key))
            return user.getId().intValue();

        if (ROLES_IDS.label().equals(key))
            return user.getRoleIds();

        return null;
    }

    @Override
    public Date extractExpiration(String token) {
        getUser(token);
        return new Date(Long.MAX_VALUE);
    }

    private MockUser getUser(String token) {
        return MockUsers.findByUsername(token)
                .orElseThrow(() -> new AuthorizationException(USER_NOT_FOUND, token));
    }
}
