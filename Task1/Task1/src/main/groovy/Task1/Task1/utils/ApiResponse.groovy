package Task1.Task1.utils

import groovy.transform.builder.Builder
import groovy.transform.Canonical

@Builder
@Canonical
class ApiResponse<T> {

    String message
    int statusCode
    T data

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .message(message)
                .statusCode(200)
                .data(data)
                .build()
    }


    static <T> ApiResponse<T> error(String message, int code) {
        return ApiResponse.<T>builder()
                .message(message)
                .statusCode(code)
                .data(null)
                .build()
    }
}