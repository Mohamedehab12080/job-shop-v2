package com.jobshop.lib.proxy.model.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.jobshop.lib.proxy.model.enums.ClientTypes;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProxyConfig {
    private ClientTypes clientType;
    private RESTClientProxyConfig rest;

}