package org.payment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "integrations.executors")
public class ExecutorsProperties {
    private final RestTemplateProperties productExecutorClient;

    public ExecutorsProperties(RestTemplateProperties productExecutorClient) {
        this.productExecutorClient = productExecutorClient;
    }

    public RestTemplateProperties getProductClientExecutorClient() {
        return productExecutorClient;
    }
}
