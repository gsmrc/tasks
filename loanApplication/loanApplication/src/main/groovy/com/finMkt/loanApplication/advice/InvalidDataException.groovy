package com.finMkt.loanApplication.advice

class InvalidDataException  extends RuntimeException{
    InvalidDataException(String message)
    {
        super(message)
    }
}
