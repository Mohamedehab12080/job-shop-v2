package com.jobshop.platform.post.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostDeletedEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long postId;

    @Override
    public String getIdentifier() {
        return postId != null ? String.valueOf(postId) : null;
    }
}
