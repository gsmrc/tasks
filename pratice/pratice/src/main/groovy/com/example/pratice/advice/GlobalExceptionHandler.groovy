package com.example.pratice.advice

import com.example.pratice.utils.ApiResponse
import com.example.pratice.utils.CreateResponseEntity
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    ResponseEntity<ApiResponse<String>> ProductNotFoundExceptionHandler(ProductNotFoundException ex)
    {
            return CreateResponseEntity.create(ApiResponse.error(400));
    }


    @ExceptionHandler(InvalidDataException.class)
    ResponseEntity<ApiResponse<String>> InvalidDataExceptionHandler(InvalidDataException exception)
    {
        return  CreateResponseEntity.create(ApiResponse.error(400));
    }

}
