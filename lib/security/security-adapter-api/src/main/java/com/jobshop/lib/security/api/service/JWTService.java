package com.jobshop.lib.security.api.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface JWTService {
    String generateToken(String username, Map<String, Object> claims);

    String extractUserName(String token);

    List<Integer> extractRoleIds(String token);

    Object extractClaim(String token, String key);

    Date extractExpiration(String token);
}
