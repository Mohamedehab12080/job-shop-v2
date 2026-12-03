package com.jobshop.platform.file.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum FileEvents implements Events {
    UPLOAD_FILE(290101, FileDomains.FILE),
    DOWNLOAD_FILE(290102, FileDomains.FILE),
    DELETE_FILE(290103, FileDomains.FILE),
    ORPHAN_DELETE_FILE(290104, FileDomains.FILE);

    private final Integer id;
    private final Domains domain;
}
