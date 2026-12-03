package com.jobshop.lib.proxy.model.config;

public class ProxyAdapterVariables {
    public static final String PROXY_CLIENT_MODE_REST = "REST";
    public static final String PROXY_CLIENT_MODE_FEIGN = "FEIGN";
    public static final String PROXY_CLIENT_MODE_LOCAL = "LOCAL";
    public static final String PROXY_CLIENT_MODE_MQ = "MQ";

    public static final String REST_CLIENT_CLASS_PATH = "org.springframework.web.client.RestClient";
    public static final String FEIGN_CLIENT_CLASS_PATH = "org.springframework.cloud.openfeign.FeignClient";
    public static final String MQ_CLIENT_CLASS_PATH = "com.jobshop.lib.mq.core.service.MQClientServiceImpl";

    public static final String PROXY_SERVICE_BEAN_NAME_POSTFIX = "ProxyService";
    public static final String BEAN_SERIALIZER_POSTFIX = "RestClientSerializer";

}