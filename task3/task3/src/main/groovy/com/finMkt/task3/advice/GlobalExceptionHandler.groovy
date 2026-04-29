package com.finMkt.task3.advice

import com.finMkt.task3.utils.ApiResponse
import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

        @ExceptionHandler(InvalidDataException.class)
        ResponseEntity<ApiResponse<String>> invalidDataExceptionHandler(InvalidDataException exception)
        {
            ApiResponse<String> response = ApiResponse.error(400)
            return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statusCode));
        }

    @ExceptionHandler(ReferralPartnerNotFoundException.class)
    ResponseEntity<ApiResponse<String>> handleReferralPartnerNotFound(ReferralPartnerNotFoundException exception)
    {
        ApiResponse<String> response = ApiResponse.error(404)
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statusCode));
    }

}
