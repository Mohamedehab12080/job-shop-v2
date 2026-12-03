package com.jobshop.platform.file.proxy.annotation.imports;

import com.jobshop.platform.file.proxy.local.service.LocalFileProxyService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({LocalFileProxyService.class})
public class LocalProxyImport {
}
