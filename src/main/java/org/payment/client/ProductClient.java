package org.payment.client;

import org.payment.dto.ProductResponseDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Component
public class ProductClient {
    private final RestTemplate productRestClient;

    public ProductClient(RestTemplate productRestClient) {
        this.productRestClient = productRestClient;
    }

    public List<ProductResponseDto> findByUser(Long userId) {
        ResponseEntity<List<ProductResponseDto>> response = productRestClient.exchange(
                "/user/{userId}",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ProductResponseDto>>() {},
                Collections.singletonMap("userId", userId)
        );

        return response.getBody();
    }

    public ProductResponseDto findById(Long productId) {
        ResponseEntity<ProductResponseDto> response = productRestClient.getForEntity(
                "/{productId}",
                ProductResponseDto.class,
                Collections.singletonMap("productId", productId)
        );

        return response.getBody();
    }
}