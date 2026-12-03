package com.jobshop.lib.security.api.service;

public interface SecurityService {

    String encryptPassword(String password);

    Boolean comparePasswords(String unHashedPassword, String hashedPassword);
}
