package com.jobshop.platform.user.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisteredEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long userId;
    private String email;
    private String userName;
    private String role;
    private String verificationToken;
    private String verificationUrl;

    @Override
    public String getIdentifier() {
        return userId != null ? String.valueOf(userId) : email;
    }
}
