package com.finmkt.producerconsumer.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder

@Canonical
@Builder
class ApiResponse<T> {

    String message;
    int statuscode;
    T data;

    public static <E> ApiResponse<E> success(String message,int statuscode,E data)
    {

        return ApiResponse.<E>builder()
        .message(message)
        .statuscode(statuscode)
        .data(data)
        .build()
    }

    public static <E> ApiResponse<E> error(String message,int statuscode , E data)
    {
        return ApiResponse.<E>builder()
        .message(message)
        .data(data)
        .statuscode(statuscode)
        .build();
    }

}
