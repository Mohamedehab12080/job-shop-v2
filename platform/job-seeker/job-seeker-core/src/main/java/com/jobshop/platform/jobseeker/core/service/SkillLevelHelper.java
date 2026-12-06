package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.platform.jobseeker.model.enums.JobSeekerErrors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Normalizes numeric 1..10 skill proficiency levels and maps them to human-readable
 * categories (Beginner 1-3, Intermediate 4-7, Advanced 8-10) across storage and VTO views.
 */
public final class SkillLevelHelper {

    public static final int DEFAULT_LEVEL = 5;
    private static final Pattern NUMBER_PATTERN = Pattern.compile("^\\s*(\\d{1,2})(?:\\s*/\\s*10)?\\s*$");

    private SkillLevelHelper() {
    }

    public static Integer resolveLevel(Integer requestedLevel, String requestedDegree) {
        if (requestedLevel != null) {
            validateRange(requestedLevel);
            return requestedLevel;
        }
        if (requestedDegree == null || requestedDegree.isBlank()) {
            return DEFAULT_LEVEL;
        }
        String trimmed = requestedDegree.trim();
        Matcher numeric = NUMBER_PATTERN.matcher(trimmed);
        if (numeric.matches()) {
            int parsed = Integer.parseInt(numeric.group(1));
            validateRange(parsed);
            return parsed;
        }
        if (trimmed.matches("^-?\\d+$")) {
            throw new BusinessException(JobSeekerErrors.INVALID_SKILL_LEVEL, trimmed);
        }
        String upper = trimmed.toUpperCase();
        return switch (upper) {
            case "BEGINNER", "BASIC", "NOVICE" -> 2;
            case "INTERMEDIATE", "MID", "MEDIUM" -> 5;
            case "ADVANCED" -> 8;
            case "EXPERT", "MASTER" -> 10;
            default -> DEFAULT_LEVEL;
        };
    }

    public static String categorize(Integer level) {
        if (level == null) {
            return "Intermediate";
        }
        if (level <= 3) {
            return "Beginner";
        }
        if (level <= 7) {
            return "Intermediate";
        }
        return "Advanced";
    }

    public static String formatDisplayDegree(Integer level, String existingDegree) {
        if (level != null) {
            return categorize(level) + " (" + level + "/10)";
        }
        if (existingDegree != null && !existingDegree.isBlank()) {
            Integer inferred = resolveLevel(null, existingDegree);
            return categorize(inferred) + " (" + inferred + "/10)";
        }
        return null;
    }

    private static void validateRange(int level) {
        if (level < 1 || level > 10) {
            throw new BusinessException(JobSeekerErrors.INVALID_SKILL_LEVEL, level);
        }
    }
}
