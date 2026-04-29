package com.example.pratice.advice

class ProductNotFoundException extends RuntimeException{
    ProductNotFoundException(String message)
    {
        super(message)
    }
}
