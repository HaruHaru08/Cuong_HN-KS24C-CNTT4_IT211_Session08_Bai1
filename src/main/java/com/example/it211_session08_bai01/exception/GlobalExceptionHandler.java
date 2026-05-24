package com.example.it211_session08_bai01.exception;

import com.example.it211_session08_bai01.model.dto.response.ApiDataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiDataResponse<Void>> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.badRequest().body(ApiDataResponse.<Void>builder()
                .success(false).message(e.getMessage()).httpStatus(HttpStatus.BAD_REQUEST).build());
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ApiDataResponse<Void>> handleSecurityException(SecurityException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ApiDataResponse.<Void>builder()
                .success(false).message(e.getMessage()).httpStatus(HttpStatus.FORBIDDEN).build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Void>> handleValidationException(MethodArgumentNotValidException e) {
        String errors = e.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest().body(ApiDataResponse.<Void>builder()
                .success(false).message(errors).httpStatus(HttpStatus.BAD_REQUEST).build());
    }
}