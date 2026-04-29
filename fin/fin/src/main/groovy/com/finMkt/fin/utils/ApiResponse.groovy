package com.finMkt.fin.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder


@Canonical
@Builder
class ApiResponse <T>{

    int code
    String message
    T data

    static <E> ApiResponse<E> success(int code,String message,E data)
    {
        return ApiResponse.<E>builder()
        .message(message)
        .code(code)
        .data(data)
        .build()
    }

    static <E> ApiResponse<E> failure(int code , String message,E data)
    {
        return ApiResponse.<E>builder()
        .code(code)
        .message(message)
        .data(data)
        .build();

    }
}
