package com.finMkt.loanApplication.utils

import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity

class CreateResponseEntity {

    public static <T> ResponseEntity<ApiResponse<T>>create(ApiResponse<T> response)
    {
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statuscode));
    }
}
