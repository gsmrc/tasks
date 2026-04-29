package com.finmkt.producerconsumer.utils

import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity

class CreateResponseEntity {

    public static <E> ResponseEntity<ApiResponse<E>> success(ApiResponse response)
    {
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.statuscode))
    }

    public static <E> ResponseEntity<ApiResponse<E>> error(ApiResponse response)
    {
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.statuscode))
    }

}
