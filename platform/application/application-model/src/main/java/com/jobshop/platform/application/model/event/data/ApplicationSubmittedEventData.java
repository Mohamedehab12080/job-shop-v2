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
public class ApplicationSubmittedEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long applicationId;
    private Long postId;
    private String postTitle;
    private Long companyId;
    private String companyName;
    private Long employerUserId;
    private Long jobSeekerId;
    private Long jobSeekerUserId;
    private String jobSeekerName;
    private Double matchRatio;
    private Integer matchPercentage;

    @Override
    public String getIdentifier() {
        return applicationId != null ? String.valueOf(applicationId) : null;
    }
}
