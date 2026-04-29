package com.finmkt.producerconsumer.advice

class UsernameNotFoundException extends RuntimeException{

    UsernameNotFoundException(String message)
    {
        super(message)
    }
}
