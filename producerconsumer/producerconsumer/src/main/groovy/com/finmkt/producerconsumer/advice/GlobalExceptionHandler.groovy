package com.finmkt.producerconsumer.advice

import com.finmkt.producerconsumer.utils.ApiResponse
import com.finmkt.producerconsumer.utils.CreateResponseEntity
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(InvalidDataException.class)
    ResponseEntity<ApiResponse<String>> InvalidDataExceptionHandler(InvalidDataException exception)
    {
        return CreateResponseEntity.error(
                ApiResponse.error(
                        exception.getMessage(),400,null
                )
        );
    }
}
