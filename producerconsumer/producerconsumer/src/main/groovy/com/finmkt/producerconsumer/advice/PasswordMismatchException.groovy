package com.finmkt.producerconsumer.advice

class PasswordMismatchException extends RuntimeException{
    PasswordMismatchException(String message)
    {
        super(message)
    }
}
