package org.payment.exception;

import lombok.Getter;
import org.payment.dto.ResourceErrorResponseDto;

@Getter
public class ResourceUnavailableException extends RuntimeException {
  private final ResourceErrorResponseDto errorDetails;

  public ResourceUnavailableException(String message, ResourceErrorResponseDto errorDetails) {
    super(message);
    this.errorDetails = errorDetails;
  }

}
