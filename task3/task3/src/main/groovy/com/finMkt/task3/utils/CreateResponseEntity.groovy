package com.finMkt.task3.utils

import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity

class CreateResponseEntity {

    public static ResponseEntity<ApiResponse<?>> create(ApiResponse response)
    {
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statusCode));
    }

}
