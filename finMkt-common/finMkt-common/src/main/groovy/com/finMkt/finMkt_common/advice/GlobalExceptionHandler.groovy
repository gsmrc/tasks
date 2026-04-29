package com.finMkt.finMkt_common.advice

import com.finMkt.finMkt_common.utils.ApiResponse
import com.finMkt.finMkt_common.utils.CreateResponseEntity
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(InvalidDataException.class)
    <T> ResponseEntity<ApiResponse<T>> InvalidDataExceptionHandler(InvalidDataException exception)
    {
        return CreateResponseEntity.badRequest(ApiResponse.badRequest(exception.getMessage(),null))
    }

    @ExceptionHandler(UserAlreadyExists.class)
    <T> ResponseEntity<ApiResponse<T>> UserAlreadyExistsHandler(UserAlreadyExists exception)
    {
        return CreateResponseEntity.error(ApiResponse.error(exception.getMessage(),400));
    }

}
