package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum ImageFormats {
    PNG("png");

    private final String extension;
}
