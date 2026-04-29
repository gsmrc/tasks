package com.example.Task1.utils
import groovy.transform.Canonical
import groovy.transform.builder.Builder

@Canonical
@Builder
class ApiResponse<T> {
    String message;
    int statuscode;
    T data;


    public static <T> ApiResponse<T> success(String message,int code,T data)
    {
        return ApiResponse.<T>builder()
        .data(data)
        .message(message)
        .statuscode(code)
        .build();

    }


    public static <T> ApiResponse<T> error(String message,int code)
    {
        return ApiResponse.<T>builder()
        .message(message)
        .statuscode(code)
        .data("Invalid Details")
        .build();

    }
}


