package com.jobshop.platform.user.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PasswordResetEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long userId;
    private String email;
    private String userName;
    private String resetToken;
    private String resetUrl;
    private LocalDateTime expiresOn;

    @Override
    public String getIdentifier() {
        return userId != null ? String.valueOf(userId) : email;
    }
}
