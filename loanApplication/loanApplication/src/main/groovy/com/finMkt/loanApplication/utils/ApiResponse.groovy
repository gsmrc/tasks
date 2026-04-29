package com.finMkt.loanApplication.utils

import groovy.transform.Canonical
import groovy.transform.builder.Builder

@Builder
@Canonical
class ApiResponse <T>{
    String message;
    T data;
    int statuscode;

    public static <E> ApiResponse<E> success(E data, String message,int statuscode)
    {
        return ApiResponse.<E>builder()
        .message(message)
        .data(data)
        .statuscode(statuscode)
        .build();
    }

    public static <E> ApiResponse<E> error(E data,String message,int statuscode)
    {
        return ApiResponse.<E>builder()
        .message(message)
        .data(data)
        .statuscode(statuscode)
        .build()

    }
}
