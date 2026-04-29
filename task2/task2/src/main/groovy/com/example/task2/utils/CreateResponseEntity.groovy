package com.example.task2.utils

import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity

class CreateResponseEntity {

    public static <T> ResponseEntity<ApiResponse<T>> create(ApiResponse<T> response)
    {
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statuscode));
    }
}
