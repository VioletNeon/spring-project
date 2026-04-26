package org.payment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.payment.dto.ResponseErrorDto;

@RestControllerAdvice
public class ResourceExceptionHandler {

    @ExceptionHandler({ResourceUnavailableException.class, RuntimeException.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseErrorDto handleInternalServerException(RuntimeException ex) {
        ResponseErrorDto errorResponse = new ResponseErrorDto();

        errorResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        errorResponse.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        errorResponse.setMessage(ex.getMessage());

        return errorResponse;
    }

    @ExceptionHandler({ResourceBadRequestException.class, ValidationException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseErrorDto handleBadRequestException(RuntimeException ex) {
        ResponseErrorDto errorResponse = new ResponseErrorDto();

        errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponse.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());
        errorResponse.setMessage(ex.getMessage());

        return errorResponse;
    }

    @ExceptionHandler({ResourceNotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseErrorDto handleNotFoundException(ResourceNotFoundException ex) {
        ResponseErrorDto errorResponse = new ResponseErrorDto();

        errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
        errorResponse.setError(HttpStatus.NOT_FOUND.getReasonPhrase());
        errorResponse.setMessage(ex.getMessage());

        return errorResponse;
    }
}