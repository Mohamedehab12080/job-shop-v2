package com.jobshop.platform.matching.adapter.ai.config;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class MatchingAiRestClientConfig {

    @Bean(name = "matchingAiRestClient")
    @ConditionalOnMissingBean(name = "matchingAiRestClient")
    public RestClient matchingAiRestClient(
            ObjectProvider<RestClient.Builder> builderProvider,
            MatchingAiProperties properties
    ) {
        RestClient.Builder builder = builderProvider.getIfAvailable(RestClient::builder);
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        int timeoutMs = Math.max(200, properties.getTimeoutMs());
        requestFactory.setConnectTimeout(timeoutMs);
        requestFactory.setReadTimeout(timeoutMs);
        return builder
                .baseUrl(properties.getBaseUrl())
                .requestFactory(requestFactory)
                .build();
    }
}
