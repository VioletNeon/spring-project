package org.payment.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@EnableConfigurationProperties(ExecutorsProperties.class)
public class ApplicationConfig {

    private final ExecutorsProperties executorsProperties;

    public ApplicationConfig(ExecutorsProperties executorsProperties) {
        this.executorsProperties = executorsProperties;
    }

    @Bean
    public RestTemplate productRestClient(RestTemplateResponseErrorHandler errorHandler) {
        RestTemplateProperties executorClientProperties = executorsProperties.getProductClientExecutorClient();
        
        return new RestTemplateBuilder()
                .rootUri(executorClientProperties.url())
                .connectTimeout(executorClientProperties.connectTimeout())
                .readTimeout(executorClientProperties.readTimeout())
                .errorHandler(errorHandler)
                .build();
    }
}
