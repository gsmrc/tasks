package com.example.pratice.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder


@Canonical
@Builder
class ApiResponse <T>{
    String message;
    T data;
    int statuscode;

    public static <U> ApiResponse<U> success(U data,int code)
    {
        return ApiResponse.<U>builder()
        .message("SUCCESS")
        .data(data)
        .statuscode(code)
        .build();
    }

    public static <U> ApiResponse<U> error(int code)
    {
        return ApiResponse.<String>builder()
        .statuscode(code)
        .message("Invalid Data")
        .data(null)
        .build();
    }
}
