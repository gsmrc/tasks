package com.example.Task1.advice

import com.example.Task1.utils.ApiResponse
import com.example.Task1.utils.CreateResponseEntity
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(PartnerNotFoundException.class)
    <T> ResponseEntity<ApiResponse<?>> partnerNotFoundExceptionHandler(PartnerNotFoundException exception)
    {
        ApiResponse<?> response = ApiResponse.error(exception.getMessage(),400);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
