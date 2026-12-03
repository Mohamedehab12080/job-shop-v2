package com.jobshop.platform.post.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PostDomains implements Domains {
    POST(2501, PostDomains.POST_DESTINATION),
    POST_SEARCH(2502, PostDomains.POST_SEARCH_DESTINATION);

    public static final String POST_DESTINATION = "jobshop.platform.post.post";
    public static final String POST_SEARCH_DESTINATION = "jobshop.platform.post.search";

    private final Integer id;
    private final String destination;
}
