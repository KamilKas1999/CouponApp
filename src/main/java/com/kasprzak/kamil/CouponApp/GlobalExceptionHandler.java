package com.kasprzak.kamil.CouponApp;

import com.kasprzak.kamil.CouponApp.dto.response.ErrorResponse;
import com.kasprzak.kamil.CouponApp.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CouponNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCouponNotFound(CouponNotFoundException ex) {
        var response = new ErrorResponse(
                "Coupon not found",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(CouponMaxUsageReachedException.class)
    public ResponseEntity<ErrorResponse> handleMaxUsage(CouponMaxUsageReachedException ex) {
        var response = new ErrorResponse(
                "Max usage exceed",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(CouponNotAllowedInCountryException.class)
    public ResponseEntity<ErrorResponse> handleCountryNotAllowed(CouponNotAllowedInCountryException ex) {
        var response = new ErrorResponse(
                "Invalid country",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(response);
    }

    @ExceptionHandler(InvalidCouponRequestException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRequest(InvalidCouponRequestException ex) {
        var response = new ErrorResponse(
                "Invalid request",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(CouponAlreadyUsedByUserException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyUsed(CouponAlreadyUsedByUserException ex) {
        var response = new ErrorResponse(
                "Coupon already used",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(CountryDetectionException.class)
    public ResponseEntity<ErrorResponse> handleCountryDetection(CountryDetectionException ex) {
        var response = new ErrorResponse(
                "Country detection failed",
                ex.getMessage(),
                Instant.now()
        );
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    @ExceptionHandler(CouponAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleCouponExists(CouponAlreadyExistsException ex) {
        var response = new ErrorResponse(
                "Coupon already exist",
                ex.getMessage(),
                Instant.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }



}
