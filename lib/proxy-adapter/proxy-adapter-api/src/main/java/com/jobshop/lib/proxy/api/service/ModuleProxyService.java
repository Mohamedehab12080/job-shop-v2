package com.jobshop.lib.proxy.api.service;

public interface ModuleProxyService {
    <T> T getProxy(String moduleName, Class<T> proxyInterface);
}
