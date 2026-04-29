package com.finMkt.finMkt_common.utils


import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

class CreateResponseEntity {

    static <T> ResponseEntity<ApiResponse<T>> create(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.statuscode))
    }

    static <T> ResponseEntity<ApiResponse<T>> success(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.OK)
    }

    static <T> ResponseEntity<ApiResponse<T>> created(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.CREATED)
    }

    static <T> ResponseEntity<ApiResponse<T>> badRequest(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST)
    }

    static <T> ResponseEntity<ApiResponse<T>> notFound(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND)
    }

    static <T> ResponseEntity<ApiResponse<T>> error(ApiResponse<T> response) {
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}