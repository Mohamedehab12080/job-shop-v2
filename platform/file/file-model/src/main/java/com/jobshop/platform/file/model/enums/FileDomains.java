package com.jobshop.platform.file.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum FileDomains implements Domains {
    FILE(2901, "jobshop.platform.file.file");

    public static final String FILE_TOPIC_NAME = "#{T(com.jobshop.platform.file.model.enums.FileDomains).FILE.destination()}";

    private final Integer id;
    private final String destination;
}
