package com.example.Task1.utils

import org.springframework.http.ResponseEntity
import org.springframework.http.HttpStatusCode

class CreateResponseEntity {

    public static <T> ResponseEntity<ApiResponse<T>> create(ApiResponse<T> response) {
        return ResponseEntity.status(response.getStatuscode()).body(response)
    }
}