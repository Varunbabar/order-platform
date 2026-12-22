
package com.orderplatform.payment.payment;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class PaymentExceptionHandler {

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handlePaymentNotFound(
            PaymentNotFoundException ex,
            HttpServletRequest request) {

        Map<String, Object> error = Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 404,
                "message", ex.getMessage(),
                "path", request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

@ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
public ResponseEntity<Map<String, Object>> handleInvalidPaymentUpdate(
        RuntimeException ex,
        HttpServletRequest request) {

    Map<String, Object> error = Map.of(
            "timestamp", LocalDateTime.now(),
            "status", 400,
            "message", ex.getMessage(),
            "path", request.getRequestURI()
    );

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
}
}
