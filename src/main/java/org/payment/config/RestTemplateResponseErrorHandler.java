package org.payment.config;

import org.payment.dto.ResourceErrorResponseDto;
import org.payment.exception.ResourceNotFoundException;
import org.payment.exception.ResourceUnavailableException;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResponseErrorHandler;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;

@Component
public class RestTemplateResponseErrorHandler implements ResponseErrorHandler {

    private final ObjectMapper objectMapper;

    public RestTemplateResponseErrorHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean hasError(ClientHttpResponse response) throws IOException {
        HttpStatusCode statusCode = response.getStatusCode();

        return statusCode.is4xxClientError() || statusCode.is5xxServerError();
    }

    @Override
    public void handleError(URI url, HttpMethod method, ClientHttpResponse response) throws IOException {
        ResourceErrorResponseDto resourceErrorResponseDto = objectMapper.readValue(response.getBody(), ResourceErrorResponseDto.class);

        if (response.getStatusCode().is5xxServerError()) {
            throw new ResourceUnavailableException(
                    "Service unavailable: " + resourceErrorResponseDto.message(),
                    resourceErrorResponseDto
            );
        }

        if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
            throw new ResourceNotFoundException("Product not found");
        }

        if (response.getStatusCode().isSameCodeAs(HttpStatus.BAD_REQUEST)) {
            throw new ResourceNotFoundException(
                    "Bad request to " + url.getPath() + ": " + resourceErrorResponseDto.message()
            );
        }
    }
}
