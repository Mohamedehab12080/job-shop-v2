package com.jobshop.platform.user.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FollowToggleVTO {
    private Long targetUserId;
    private Boolean followed;
    private Long followersCount;
    private UserProfileVTO targetUser;
}
