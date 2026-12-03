package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TextDirections {
    LTR("ltr"), RTL("rtl");

    private final String value;
}