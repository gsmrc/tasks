package com.finMkt.task3.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder


@Canonical
@Builder
class ApiResponse <T> {
    String message;
    int statusCode;
    T data;

    public static <U> ApiResponse<U> success(U data , int code)
    {
        return ApiResponse.<U>builder()
        .message("SUCCESS")
        .data(data)
        .statusCode(code)
        .build();
    }

    public static ApiResponse<String> error(int code)
    {
        return ApiResponse.<String>builder()
        .message("ERROR")
        .data("Invalid details..!")
        .statusCode(code)
        .build();
    }

}


