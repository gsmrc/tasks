package com.example.task2.advice

import com.example.task2.utils.ApiResponse
import com.example.task2.utils.CreateResponseEntity
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(InvalidDataException.class)
    ResponseEntity<ApiResponse<String>> InvalidDataException(InvalidDataException exception)
    {
        return CreateResponseEntity.create(ApiResponse.error(400));
    }
}
