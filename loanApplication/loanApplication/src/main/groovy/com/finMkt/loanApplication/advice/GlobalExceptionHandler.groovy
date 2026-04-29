package com.finMkt.loanApplication.advice

import com.finMkt.loanApplication.utils.ApiResponse
import com.finMkt.loanApplication.utils.CreateResponseEntity
import org.apache.coyote.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(InvalidDataException.class)
    public static <T> ResponseEntity<ApiResponse<T>> InvalidDataExceptionHandler(InvalidDataException exception)
    {
        return  CreateResponseEntity.create(
                ApiResponse.error(exception.getMessage(),"Client side error",400)
        )
    }

    @ExceptionHandler(InvalidLoanIdException.class)
    public static <T> ResponseEntity<ApiResponse<T>> InvalidLoanIdException(InvalidLoanIdException exception)
    {
        return CreateResponseEntity.create(ApiResponse.error(exception.getMessage(),"ERROR",400))
    }
}
