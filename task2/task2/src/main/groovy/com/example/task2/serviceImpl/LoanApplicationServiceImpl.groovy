package com.example.task2.serviceImpl

import ch.qos.logback.core.net.AutoFlushingObjectWriter
import com.example.task2.advice.InvalidDataException
import com.example.task2.model.LoanApplication
import com.example.task2.model.LoanApplicationDTO
import com.example.task2.repo.LoanApplicationDtoRepo
import com.example.task2.repo.LoanApplicationRepo
import com.example.task2.service.LoanApplicationService
import com.example.task2.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service


@Service
class LoanApplicationServiceImpl implements LoanApplicationService{


    @Autowired
    LoanApplicationRepo loanApplicationRepo;

    @Autowired
    LoanApplicationDtoRepo loanApplicationDtoRepo;

    @Override
    ApiResponse<?> applyLoan(LoanApplication application) {

        if(application.getLoanamount() == 0 || application.getLoanamount() < 0)
        {
            throw new InvalidDataException("Invalid data");
        }
        if(application.getLoanpurpose().trim().equals(""))
        {
            throw new InvalidDataException("Invalid data");
        }
        if(application.getReferralpartner().trim().equals(""))
        {
            throw new InvalidDataException("Invalid data")
        }

        LoanApplication check = loanApplicationRepo.save(application);
        Map<String, String> data = new HashMap<>();
        data.put("loanId", check.getId());
        return ApiResponse.success(data,200);

    }

    @Override
    ApiResponse<LoanApplicationDTO> getStatus(String loanId) {

        Optional<LoanApplication> loanOptional = loanApplicationRepo.findById(loanId)

        if (loanOptional.isEmpty()) {
            throw new InvalidDataException("Loan Application not found")
        }

        LoanApplication loanApp = loanOptional.get()

        LoanApplicationDTO dto = new LoanApplicationDTO()

        dto.loanAmount = loanApp.loanamount
        dto.loanPurpose = loanApp.loanpurpose
        dto.totalDebts = loanApp.total
        dto.referralPartner = loanApp.referralpartner
        dto.isCoApplicantAvailable = loanApp.isCoapplicantAvaliable


        dto.targetedLenders = new ArrayList<>(loanApp.targetedLenders ?: [])
        dto.targetedLenders.add("LEND_3")
        dto.targetedLenders.add("LEND_4")

        loanApp.targetedLenders = dto.targetedLenders
        loanApplicationRepo.save(loanApp)

        return ApiResponse.success(dto, 200)
    }




    @Override
    ApiResponse<LoanApplicationDTO> updateStatus(String loanId) {
        Optional<LoanApplication> loanOptional = loanApplicationRepo.findById(loanId)

        if (loanOptional.isEmpty()) {
            throw new InvalidDataException("Loan Application not found")
        }

        LoanApplication loanApp = loanOptional.get()
        loanApp.loanstatus = "PUBLISHED"
        loanApplicationRepo.save(loanApp)

        LoanApplicationDTO dto = new LoanApplicationDTO()
        dto.loanAmount = loanApp.loanamount
        dto.loanPurpose = loanApp.loanpurpose
        dto.totalDebts = loanApp.total
        dto.referralPartner = loanApp.referralpartner
        dto.isCoApplicantAvailable = loanApp.isCoapplicantAvaliable
        dto.loanStatus = loanApp.loanstatus
        dto.targetedLenders = loanApp.targetedLenders

        return ApiResponse.success(dto, 201)
    }

    @Override
    ApiResponse<LoanApplicationDTO> updation(LoanApplicationDTO applicationDTO,String loanId) {

        Optional<LoanApplicationDTO> dto =  loanApplicationDtoRepo.findById(loanId)
        if(dto.isEmpty())
        {
            throw new InvalidDataException("Data not found")
        }

        dto.loanStatus = applicationDTO.loanStatus
        dto.loanPurpose = applicationDTO.loanPurpose
        dto.referralPartner = applicationDTO.referralPartner
        dto.totalDebts = applicationDTO.totalDebts
        dto.isCoApplicantAvailable = applicationDTO.isCoApplicantAvailable
        dto.targetedLenders = applicationDTO.targetedLenders
        dto.loanAmount = applicationDTO.loanAmount
        dto.publishedAt = applicationDTO.publishedAt
        loanApplicationDtoRepo.save(dto);

        return ApiResponse.success(dto,201)
    }
}
