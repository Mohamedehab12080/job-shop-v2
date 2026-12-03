package com.jobshop.platform.user.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponseVTO {
    private String token;
    private Long userId;
    private String email;
    private String userName;
    private String role;
    private List<String> scopes;
    private boolean status;
    private String message;
}
