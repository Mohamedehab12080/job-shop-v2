package com.jobshop.lib.security.core.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.model.config.AbstractSecurityAdapterConfig;

import javax.crypto.SecretKey;
import java.util.*;
import java.util.function.Function;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.ROLES_IDS;

@Service
@RequiredArgsConstructor
public class JWTServiceImpl implements JWTService {
    private final AbstractSecurityAdapterConfig abstractSecurityAdapterConfig;
    private final SecretKey secretKey;

    @Override
    public String generateToken(String username, Map<String, Object> claims) {
        long currentTimeMillis = System.currentTimeMillis();
        JwtBuilder.BuilderClaims builderClaims = Jwts.builder().claims();
        for (String key : claims.keySet()) {
            Object value = claims.get(key);
            if (value instanceof Collection<?> values)
                builderClaims.add(key, new ArrayList<>(values));
            else
                builderClaims.add(key, value);
        }
        return builderClaims
                .subject(username)
                .issuedAt(new Date(currentTimeMillis))
                .expiration(new Date(currentTimeMillis + abstractSecurityAdapterConfig.getExpirationTimeInHours() * 60 * 60 * 1000))
                .and().signWith(secretKey).compact();
    }

    @Override
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public List<Integer> extractRoleIds(String token) {
        Object roleIdsObj = this.extractClaim(token, ROLES_IDS.label());
        if (roleIdsObj == null)
            return new ArrayList<>();
        if (roleIdsObj instanceof List<?> roleIds) {
            return roleIds.stream().map(JWTServiceImpl::toRoleId).toList();
        } else if (roleIdsObj instanceof Number roleId) {
            return List.of(roleId.intValue());
        } else
            throw new IllegalArgumentException("Invalid role IDs format in token");
    }

    private static Integer toRoleId(Object roleId) {
        if (roleId instanceof Number number)
            return number.intValue();

        throw new IllegalArgumentException("Invalid role ID in token: " + roleId);
    }

    @Override
    public Object extractClaim(String token, String key) {
        final Claims claims = extractAllClaims(token);
        return claims.get(key);
    }

    @Override
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
