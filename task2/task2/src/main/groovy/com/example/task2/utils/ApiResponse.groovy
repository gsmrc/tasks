package com.example.task2.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder


@Canonical
@Builder
class ApiResponse <T> {
    String message;
    int statuscode;
    T data;

    public static <U> ApiResponse<U> success(U data,int code)
    {
        return ApiResponse.<U>builder()
        .message("SUCCESS")
        .statuscode(code)
        .data(data)
        .build();
    }

    public static ApiResponse<String> error(int code)
    {
        return ApiResponse.<String>builder()
        .data(null)
        .statuscode(code)
        .message("Invalid Details Client Side Error..!")
        .build();
    }
}
