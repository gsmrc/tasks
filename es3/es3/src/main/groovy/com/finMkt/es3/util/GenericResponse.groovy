package com.finMkt.es3.util



class GenericResponse <T>{
    Integer statusCode
    String message
    T data

    static <T> GenericResponse<T> success(Integer statusCode,String message,T data){
        return new GenericResponse<T>(
                statusCode: statusCode,
                message: message,
                data: data
        )
    }
    static <T> GenericResponse<T> error(Integer statusCode,String message,T data){
        return new GenericResponse<T>(
                statusCode: statusCode,
                message: message,
                data: data
        )
    }
}

