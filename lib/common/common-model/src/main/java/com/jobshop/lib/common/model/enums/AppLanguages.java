package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.Locale;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AppLanguages {
    EN("En", TextDirections.LTR),
    AR("Ar", TextDirections.RTL);

    private final String attributePostfix;
    private final TextDirections direction;

    public static AppLanguages defaultLanguage() {
        return EN;
    }

    //ISO-639-1 code: "ar" or "en". Use for templates, Locale, HTML lang attribute
    public String code() {
        return name().toLowerCase();
    }

    //Java Locale for Thymeleaf / message bundles
    public Locale toLocale() {
        return Locale.forLanguageTag(code());
    }
}