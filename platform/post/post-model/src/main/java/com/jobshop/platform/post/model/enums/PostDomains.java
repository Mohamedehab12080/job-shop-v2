package com.jobshop.platform.post.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PostDomains implements Domains {
    POST(2501, "jobshop.platform.post.post"),
    POST_SEARCH(2502, "jobshop.platform.post.search");

    private final Integer id;
    private final String destination;
}
