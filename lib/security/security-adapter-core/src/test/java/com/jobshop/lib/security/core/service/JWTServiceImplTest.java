package com.jobshop.lib.security.core.service;

import com.jobshop.lib.security.model.config.AbstractSecurityAdapterConfig;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.ROLES_IDS;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * The JSON library of jjwt (jjwt-gson) reads the claims the services rely on with the same Java types as before
 * (jjwt-jackson) closely enough for the services: USER_ID as a number, ROLES_IDS as a list of integers.
 */
class JWTServiceImplTest {

    private static final SecretKey KEY = Keys.hmacShaKeyFor(
            "test-only-secret-key-for-jjwt-json-compatibility!".getBytes(StandardCharsets.UTF_8));

    /**
     * Issued with jjwt-jackson 0.13.0 and the key above: USER_ID 15, ROLES_IDS [1, 2], subject "admin", expires in 2100.
     */
    private static final String TOKEN_ISSUED_WITH_JJWT_JACKSON = "eyJhbGciOiJIUzM4NCJ9."
            + "eyJVU0VSX0lEIjoxNSwiUk9MRVNfSURTIjpbMSwyXSwic3ViIjoiYWRtaW4iLCJpYXQiOjE3NjM4ODQ4MDAsImV4cCI6NDEwMjQ0NDgwMH0."
            + "8craQ7BvuE5j9Fc9zNEteXhe-WOAGmkjJ0agNlaqXW5sT9AOeHEVx3Ia6mHdLko3";

    private JWTServiceImpl jwtService;

    @BeforeEach
    void setUp() {
        AbstractSecurityAdapterConfig config = new AbstractSecurityAdapterConfig() {
        };
        config.setExpirationTimeInHours(24L);
        jwtService = new JWTServiceImpl(config, KEY);
    }

    @Test
    void newToken_claimsKeepTheirTypes() {
        String token = jwtService.generateToken("admin", Map.of(
                USER_ID.label(), 15,
                ROLES_IDS.label(), List.of(1, 2)));

        assertClaims(token);
    }

    @Test
    void tokenIssuedWithJjwtJackson_isStillAccepted() {
        assertClaims(TOKEN_ISSUED_WITH_JJWT_JACKSON);
    }

    @Test
    void singleRoleId_isReadAsList() {
        String token = jwtService.generateToken("admin", Map.of(USER_ID.label(), 15, ROLES_IDS.label(), 3));

        assertEquals(List.of(3), jwtService.extractRoleIds(token));
    }

    private void assertClaims(String token) {
        assertEquals("admin", jwtService.extractUserName(token));
        // Gson reads JSON integers as Long, Jackson read them as Integer: the callers read a Number
        Object userId = jwtService.extractClaim(token, USER_ID.label());
        assertInstanceOf(Number.class, userId);
        assertEquals(15L, ((Number) userId).longValue());
        assertEquals(List.of(1, 2), jwtService.extractRoleIds(token));
    }
}
