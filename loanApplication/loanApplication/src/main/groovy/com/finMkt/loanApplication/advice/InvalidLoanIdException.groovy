package com.finMkt.loanApplication.advice

class InvalidLoanIdException extends RuntimeException{
    InvalidLoanIdException(String message)
    {
        super(message)
    }
}
