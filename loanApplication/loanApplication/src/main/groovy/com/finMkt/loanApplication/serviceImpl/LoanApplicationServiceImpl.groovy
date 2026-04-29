package com.finMkt.loanApplication.serviceImpl

import com.finMkt.loanApplication.advice.InvalidDataException
import com.finMkt.loanApplication.advice.InvalidLoanIdException
import com.finMkt.loanApplication.model.LoanApplication
import com.finMkt.loanApplication.repo.LoanApplicationRepo
import com.finMkt.loanApplication.service.LoanApplicationService
import com.finMkt.loanApplication.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

import java.time.Instant

@Service
class LoanApplicationServiceImpl implements LoanApplicationService {

    @Autowired
    LoanApplicationRepo loanApplicationRepo;

    @Override
    ApiResponse<?> applyLoan(Map<String, Object> data) {
        LoanApplication loanApplication = LoanApplication.builder()
                .referralPartner(data.get("referralPartner"))
                .loanAmount(data.get("loanAmount"))
                .loanPurpose(data.get("loanPurpose"))
                .totalDebts(data.get("totalDebts"))
                .isCoApplicantAvailable(data.get("isCoApplicantAvailable"))
                .targetedLenders(new ArrayList<>(List.of("LEND_1", "LEND_2")))
                .loanStatus("PRIMARY_APPLICATION_IN_PROGRESS")
                .dateOfPublish(Instant.now().toString())
                .build();

        loanApplicationRepo.save(loanApplication);

        return ApiResponse.success("Loan Applied Successfully", "SUCCESS", 201);

    }

    @Override
    ApiResponse<?> getLoanapplication(String loanId) {

        if (loanId.trim().equals("")) {
            throw new InvalidDataException("LoanId is Incorrect..!")
        }

        Optional<LoanApplication> loanApplication = loanApplicationRepo.findById(loanId);
        if (loanApplication.isEmpty()) {
            throw new InvalidLoanIdException("No application is found using this loan Id")
        }

        return ApiResponse.success(loanApplication.get(), "SUCCESS", 200);

    }

    @Override
    ApiResponse<String> updateLenders(String loanId, Map<String, Object> data) {

        if (loanId.trim().equals("")) {
            throw new InvalidDataException("Invalid data..!")
        }
        Optional<LoanApplication> loanApplication = loanApplicationRepo.findById(loanId);
        if (loanApplication.isEmpty()) {
            throw new InvalidLoanIdException("Check the Loan Id AND SEND it again")
        }

        println(data)
        LoanApplication loanApplication1 = loanApplication.get();
        loanApplication1.targetedLenders = data.get("targetedLenders")
        loanApplication1.dateOfPublish = Instant.now().toString()
        loanApplication1.loanStatus = data.get("loanStatus")

        loanApplicationRepo.save(loanApplication1);

        Map<String, String> data1 = new HashMap<>();
        data1.put("loanId", loanId)
        return ApiResponse.success(data1, "SUCCESS", 200)
    }

    @Override
    ApiResponse<?> updation(String loanId, LoanApplication dataapplication) {
        Optional<LoanApplication> existingApp = loanApplicationRepo.findById(loanId)

        if (existingApp.isEmpty()) {
            throw new InvalidLoanIdException("Loan ID ${loanId} not found.")
        }

        dataapplication.id = existingApp.get().id
        dataapplication.dateOfPublish = java.time.Instant.now().toString()

        loanApplicationRepo.save(dataapplication)

        Map<String, String> responseData = [loanId: loanId]
        return ApiResponse.success(responseData, "Update Success", 200)
    }

}
