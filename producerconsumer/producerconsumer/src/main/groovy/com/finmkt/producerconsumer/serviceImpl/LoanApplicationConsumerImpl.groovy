package com.finmkt.producerconsumer.serviceImpl

import com.finmkt.producerconsumer.model.LoanApplication
import com.finmkt.producerconsumer.repo.LoanApplicationRepo
import com.finmkt.producerconsumer.service.LoanApplicationConsumer
import com.finmkt.producerconsumer.utils.Queues
import groovy.util.logging.Slf4j
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jms.annotation.JmsListener
import org.springframework.stereotype.Component


@Component
@Slf4j
class LoanApplicationConsumerImpl implements LoanApplicationConsumer{

    @Autowired
    LoanApplicationRepo loanApplicationRepo;

    @Override
    @JmsListener(destination = "PROGRESS_QUEUE")
    void LoanApplicationProcessor(LoanApplication loanApplication) {


        if (loanApplication.creditscore > 700 && loanApplication.loanamount < 50000) {
            loanApplication.loanstatus = "APPROVED"
            loanApplication.iscoapplicantavaliable = true
        }
        else if (loanApplication.creditscore > 500) {
            loanApplication.loanstatus = "PENDING"
        }
        else {
            loanApplication.loanstatus = "REJECTED"
            loanApplication.iscoapplicantavaliable = false
        }

        log.info("${loanApplication}" + "this application")
        log.info("${this}")
        loanApplicationRepo.save(loanApplication)
    }
}
