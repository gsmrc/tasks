package com.finMkt.finMkt_Task4.ServiceImpl

import com.finMkt.finMkt_Task4.Repo.ApplicationRepo
import com.finMkt.finMkt_Task4.model.Application
import com.finMkt.finMkt_Task4.service.ApplicationService
import com.finMkt.finMkt_common.advice.InvalidDataException
import com.finMkt.finMkt_common.dto.ApplicationDto
import com.finMkt.finMkt_common.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    ApplicationRepo applicationRepo

    Boolean validation(Object data) {
        if (data == null) return true
        if (data instanceof String) {
            return data.trim().isEmpty()
        }
        return false
    }

    @Override
    ApiResponse<Map<String, String>> applyLoan(ApplicationDto applicationDto) {
        println(applicationDto.toString())
        if (validation(applicationDto.loanPurpose) ||
                validation(applicationDto.loanAmount) ||
                validation(applicationDto.referralPartner) ||
                validation(applicationDto.totalDebts)) {
            throw new InvalidDataException("Invalid fields check once..")
        }
        println(applicationDto)

        Application application = Application.builder()
                .loanAmount(applicationDto.loanAmount)
                .loanPurpose(applicationDto.loanPurpose)
                .isCoApplicantAvailable(applicationDto.isCoApplicantAvailable)
                .totalDebts(applicationDto.totalDebts)
                .loanStatus("PRIMARY_APPLICATION_IN_PROGRESS")
                .referralPartner(applicationDto.referralPartner)
                .targetedLenders(new ArrayList<String>())
                .publishedAt(Instant.now().toString())
                .build()

        println(application.toString())

        Application savedApplication = applicationRepo.save(application)

        Map<String, String> responseData = new HashMap<>()
        responseData.put("loanid", savedApplication.id)

        return ApiResponse.success(responseData)
    }

    @Override
    ApiResponse<?> getApplication(String loanid) {
        if(validation(loanid))
        {
            throw new InvalidDataException("Invalid loan ID")
        }

        Optional<Application> application = applicationRepo.findById(loanid);
        return ApiResponse.success(application.get());
    }

    @Override
    ApiResponse<?> updateLenders(Map<String, Object> data,String loanid) {

        if(validation(loanid))
        {
            throw  new InvalidDataException("Invalid loanid")
        }
        Optional<Application> application = applicationRepo.findById(loanid);
        Application application1 = application.get();
        application1.loanStatus =data.get("loanStatus")
        application1.targetedLenders = data.get("targetedLenders")
        application1.publishedAt = Instant.now().toString()

        applicationRepo.save(application1);

        Map<String,String> resData = new HashMap<>();
        resData.put("loanid",application1.id)
        return ApiResponse.success(resData);

    }

    @Override
    ApiResponse<?> updateApplication(Application application, String loanid) {

        if(validation(loanid))
        {
            throw new InvalidDataException("Invalid Loan Id")
        }

        application.id = loanid;
        applicationRepo.save(application)

        Map<String,String> data = new HashMap<>();
        data.put("loanid",application.id)
        return ApiResponse.success(data)
    }
}