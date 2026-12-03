package com.jobshop.platform.file.annotation.config;

import com.jobshop.platform.file.model.config.AbstractFileConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import static com.jobshop.lib.common.model.config.CommonVariables.APPLICATION_PROPERTIES_PATH;
import static com.jobshop.platform.file.model.config.FileVariables.MODULE_PATH;
import static com.jobshop.platform.file.model.config.FileVariables.PROPERTY_FILE_PATH;

@Configuration
@ConfigurationProperties(prefix = MODULE_PATH)
@PropertySource(value = "${" + PROPERTY_FILE_PATH + ":" + APPLICATION_PROPERTIES_PATH + "}", ignoreResourceNotFound = true)
public class FileConfig extends AbstractFileConfig {
}
