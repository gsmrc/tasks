package com.finMkt.finMkt_common.advice

class InvalidDataException extends RuntimeException{
    InvalidDataException(String message)
    {
        super(message)
    }
}
