package org.henrikjavayh.ee_uppgifter_gradle.messagepackage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.util.List;

@RestControllerAdvice
public class ValidationAdvice {

    private static final Logger log = LoggerFactory.getLogger(ValidationAdvice.class);

    record ValidationError(String field, String message) {}
    record ApiErrorResponse(int status, String error, List<ValidationError> details) {}

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationErrors(WebExchangeBindException exception) {
        var errorDetailList = exception.getFieldErrors().stream()
                .map(fieldError -> new ValidationError(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();

        log.warn("Validation failed: {} errors -> {}", errorDetailList.size(), errorDetailList);

        return ResponseEntity.badRequest().body(
                new ApiErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        errorDetailList
                )
        );
    }

}
