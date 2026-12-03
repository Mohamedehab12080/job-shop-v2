package com.jobshop.platform.file.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractFileConfig {
    private String rootBaseUrl = System.getProperty("java.io.tmpdir") + "/jobshop-files";
    private Integer fileCleanupSchedulerIntervalInMin = 15;
}
