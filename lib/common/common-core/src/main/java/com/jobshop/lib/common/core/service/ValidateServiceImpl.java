package com.jobshop.lib.common.core.service;

import org.springframework.stereotype.Service;
import com.jobshop.lib.common.api.service.ValidateService;
import com.jobshop.lib.common.model.exception.BusinessException;

import java.time.LocalDate;
import java.time.LocalTime;

import static com.jobshop.lib.common.model.enums.CommonErrors.*;

@Service
public class ValidateServiceImpl implements ValidateService {

    @Override
    public void validateFromToDateFilters(LocalDate from, LocalDate to) {
        if(from!= null && to!= null){
            if(to.isBefore(from))
                throw new BusinessException(INVALID_DATE_RANGE_FROM_AFTER_TO);
        }
    }

    @Override
    public void validateFromToTimeFilters(LocalTime from, LocalTime to) {
        if(from!= null && to!= null){
            if(to.isBefore(from))
                throw new BusinessException(INVALID_TIME_RANGE_FROM_AFTER_TO);
        }
    }

    @Override
    public void validateMinMaxFilters(Double min, Double max) {
        if(min != null && max != null){
            if(max < min)
                throw new BusinessException(INVALID_VALUE_RANGE_MIN_AFTER_MAX);
        }
    }
}
