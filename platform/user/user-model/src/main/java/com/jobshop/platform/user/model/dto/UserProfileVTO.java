package com.jobshop.platform.user.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileVTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String role;
    private String address;
    private String picture;
    private String coverImage;
    private String gender;
    private Boolean isEnabled;
    private List<String> contacts;
    private Boolean reqUser;
    private Boolean followed;
    private Long followersCount;
    private Long followingsCount;
    private LocalDateTime createdOn;
}
