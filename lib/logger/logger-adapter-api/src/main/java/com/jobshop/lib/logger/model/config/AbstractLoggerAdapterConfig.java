package com.jobshop.lib.logger.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractLoggerAdapterConfig {
    private Boolean isFnExecutionTimeLogEnabled = true;
    private Boolean isFnInputOutputLogEnabled = true;
}
