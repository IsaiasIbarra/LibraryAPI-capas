package com.Isaias.library_mgt_capas.shared.exception;

import com.Isaias.library_mgt_capas.shared.constant.ExceptionMessage;
import com.Isaias.library_mgt_capas.shared.exception.model.ArgumentNotValidError;
import com.Isaias.library_mgt_capas.shared.exception.model.ErrorResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException exception, WebRequest request) {
        ErrorResponse error = new ErrorResponse();
        extractedError(HttpStatus.NOT_FOUND, request, error, exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ArgumentNotValidError> handleInvalidArgument(MethodArgumentNotValidException exception,
                                                                       WebRequest request) {
        log.error("Unexpected error", exception);
        ArgumentNotValidError validError = new ArgumentNotValidError();
        Map<String, List<String>> validationErrors = new HashMap<>();

        exception.getBindingResult()
                 .getFieldErrors()
                 .forEach(fieldError -> {
                     validationErrors.computeIfAbsent(fieldError.getField(), k -> new ArrayList<>())
                                     .add(fieldError.getDefaultMessage());
                 });

        extractedError(HttpStatus.BAD_REQUEST, request, validError, ExceptionMessage.BAD_REQUEST);
        validError.setValidationErrors(validationErrors);

        return ResponseEntity.badRequest()
                             .body(validError);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleInternalServerError(Exception exception, WebRequest request) {
        log.error("Unexpected error", exception);
        ErrorResponse error = new ErrorResponse();
        extractedError(HttpStatus.INTERNAL_SERVER_ERROR, request, error, ExceptionMessage.INTERNAL_SERVER_ERROR);
        return ResponseEntity.internalServerError()
                             .body(error);

    }

    private static void extractedError(HttpStatus httpStatus, WebRequest request, ErrorResponse error, String message) {
        error.setTimestamp(Instant.now());
        error.setStatus(httpStatus.value());
        error.setError(httpStatus.name());
        error.setMessage(message);
        error.setPath(getExtractPath(request));
    }

    private static String getExtractPath(WebRequest request) {
        return request.getDescription(false)
                      .replace("uri=", "");
    }
}
