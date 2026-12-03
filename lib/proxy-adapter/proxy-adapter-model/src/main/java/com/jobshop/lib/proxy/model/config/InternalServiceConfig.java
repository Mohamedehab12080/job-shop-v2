package com.jobshop.lib.proxy.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Base64;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternalServiceConfig {
    private String username;
    private String password;

    public String getInternalRESTBasicToken() {
        String decodedToken = this.username + ":" + this.password;
        return Base64.getEncoder().encodeToString(decodedToken.getBytes());
    }
}
