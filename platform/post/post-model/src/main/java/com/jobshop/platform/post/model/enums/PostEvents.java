package com.jobshop.platform.post.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.post.model.enums.PostDomains.POST;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PostEvents implements Events {
    POST_PUBLISHED(250101, POST),
    POST_DELETED(250102, POST);

    private final Integer id;
    private final Domains domain;
}
