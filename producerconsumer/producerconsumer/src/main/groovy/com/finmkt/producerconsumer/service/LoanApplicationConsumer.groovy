package com.finmkt.producerconsumer.service

import com.finmkt.producerconsumer.model.LoanApplication
import org.springframework.jms.annotation.JmsListener

interface LoanApplicationConsumer {

    @JmsListener(destination = "PROGRESS_QUEUE")
    void LoanApplicationProcessor(LoanApplication loanApplication);

}
