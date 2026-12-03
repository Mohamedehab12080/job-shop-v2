package com.jobshop.lib.common.api.service;

import java.time.LocalDate;
import java.time.LocalTime;

public interface ValidateService {
    void validateFromToDateFilters(LocalDate from, LocalDate to);
    void validateFromToTimeFilters(LocalTime from, LocalTime to);
    void validateMinMaxFilters(Double min, Double max);
}
