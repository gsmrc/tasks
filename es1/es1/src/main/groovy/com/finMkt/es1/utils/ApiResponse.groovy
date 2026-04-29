package com.finMkt.es1.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder

@Canonical
@Builder
class ApiResponse <T>{

    String message
    int code
    T data

    public static <E> ApiResponse<E> success(int code , String message , E data )
    {
        return ApiResponse.<E>builder()
        .data(data)
        .code(code)
        .message(message)
        .build();
    }

    public static <E> ApiResponse<E> error(int code, String message,E data)
    {
        return ApiResponse.<E>builder()
        .code(code)
        .message(message)
        .data(data)
        .build();
    }
}
