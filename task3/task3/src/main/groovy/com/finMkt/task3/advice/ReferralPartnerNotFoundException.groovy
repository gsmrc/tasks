package com.finMkt.task3.advice

class ReferralPartnerNotFoundException extends RuntimeException{
    ReferralPartnerNotFoundException(String message){
        super(message)
    }
}
