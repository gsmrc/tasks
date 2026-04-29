package com.finMkt.finMkt_common.advice

class UserAlreadyExists extends RuntimeException{

    UserAlreadyExists(String message)
    {
        super(message)
    }
}
