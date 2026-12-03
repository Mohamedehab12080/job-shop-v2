package com.jobshop.lib.proxy.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class AbstractProxyConfig {
    private Map<String, ProxyConfig> proxies;
    private InternalServiceConfig internalService;
}
