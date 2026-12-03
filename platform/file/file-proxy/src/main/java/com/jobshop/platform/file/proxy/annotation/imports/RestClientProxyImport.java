package com.jobshop.platform.file.proxy.annotation.imports;

import com.jobshop.platform.file.proxy.rest.client.service.RestClientFileProxyService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({RestClientFileProxyService.class})
public class RestClientProxyImport {
}
