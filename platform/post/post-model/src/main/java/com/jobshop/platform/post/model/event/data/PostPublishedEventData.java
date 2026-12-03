package com.jobshop.platform.post.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostPublishedEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long postId;
    private Long companyId;
    private String title;
    private List<String> skills;
    private List<String> qualifications;

    @Override
    public String getIdentifier() {
        return postId != null ? String.valueOf(postId) : null;
    }
}
