package com.finmkt.producerconsumer.serviceImpl

import ch.qos.logback.core.net.AutoFlushingObjectWriter
import com.finmkt.producerconsumer.model.LoanApplication
import com.finmkt.producerconsumer.repo.LoanApplicationRepo
import com.finmkt.producerconsumer.service.LoanApplicationService
import com.finmkt.producerconsumer.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jms.core.JmsTemplate
import org.springframework.stereotype.Service


@Service
class LoanApplicationServiceImpl implements LoanApplicationService{

    @Autowired
    JmsTemplate jmsTemplate;

    Boolean checkIsNull(Object data) {
        if (data == null) {
            return true;
        }


        if (data instanceof String) {
            return ((String) data).trim().isEmpty();
        }

        if (data instanceof java.util.Collection) {
            return ((java.util.Collection<?>) data).isEmpty();
        }

        if (data instanceof java.util.Map) {
            return ((java.util.Map<?, ?>) data).isEmpty();
        }

        if (data.getClass().isArray()) {
            return java.lang.reflect.Array.getLength(data) == 0;
        }

        return false;
    }

    @Autowired
    LoanApplicationRepo loanApplicationRepo

    @Override
    ApiResponse<String> apply(LoanApplication application) {
        if(checkIsNull(application.loanamount) || checkIsNull(application.name) || checkIsNull(application.iscoapplicantavaliable) || checkIsNull(application.creditscore))
        {
            throw new InvalidClassException("Invalid data plese send the Valid data")
        }

            loanApplicationRepo.save(application)
            jmsTemplate.convertAndSend("PROGRESS_QUEUE",application);

        return ApiResponse.success("SUCCESS",201,null)

    }
}
