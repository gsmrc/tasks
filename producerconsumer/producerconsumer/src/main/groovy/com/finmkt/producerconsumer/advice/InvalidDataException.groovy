package com.finmkt.producerconsumer.advice

class InvalidDataException extends RuntimeException{

    InvalidDataException(String message)
    {
        super(message)
    }
}
