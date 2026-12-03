package com.jobshop.platform.application.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationDecidedEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long applicationId;
    private Long postId;
    private String postTitle;
    private String companyName;
    private Long jobSeekerId;
    private Long jobSeekerUserId;
    private String jobSeekerName;
    private String decision;
    private Long decidedByUserId;

    @Override
    public String getIdentifier() {
        return applicationId != null ? String.valueOf(applicationId) : null;
    }
}
