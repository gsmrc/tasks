package com.finMkt.finMkt_common.utils

import groovy.transform.Canonical
import groovy.transform.CompileStatic
import groovy.transform.builder.Builder
import com.fasterxml.jackson.annotation.JsonInclude
import java.time.LocalDateTime

@Canonical
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
class ApiResponse<T> {

    String message
    T data
    int statuscode
    String timestamp = LocalDateTime.now().toString()

    public static <E> ApiResponse<E> success(E data, String msg = "SUCCESS") {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(200)
                .data(data)
                .build()
    }

    public static <E> ApiResponse<E> created(E data, String msg = "RESOURCE CREATED") {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(201)
                .data(data)
                .build()
    }

    public static <E> ApiResponse<E> noContent(String msg = "NO CONTENT") {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(204)
                .build()
    }

   public static <E> ApiResponse<E> badRequest(String msg = "BAD REQUEST", E errors = null) {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(400)
                .data(errors)
                .build()
    }

    public static <E> ApiResponse<E> notFound(String msg = "RESOURCE NOT FOUND") {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(404)
                .build()
    }

   public  static <E> ApiResponse<E> error(String msg = "INTERNAL SERVER ERROR", int code = 500) {
        return ApiResponse.<E>builder()
                .message(msg)
                .statuscode(code)
                .build()
    }
}