package com.finMkt.fin.service

import com.finMkt.fin.Repo.ApplicantRequestRepo
import com.finMkt.fin.Repo.BankAccountRequestRepo
import com.finMkt.fin.model.ApplicantRequest
import com.finMkt.fin.model.BankAccountRequest
import com.finMkt.fin.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class ApplicantRequestService {

    @Autowired
    BankAccountRequestRepo bankAccountRequestRepo

    @Autowired
    ApplicantRequestRepo applicantRequestRepo

    ApiResponse<?> apply(ApplicantRequest request) {
        def validationResponse = validate(request)

        if (validationResponse != null) {
            return validationResponse
        }

        try {
            def savedData = applicantRequestRepo.save(request)
            HashMap<String,String> dataobj = [:]
            dataobj.put("id",savedData.id)

            return ApiResponse.success(201, "SUCCESS", dataobj)
        } catch (Exception e) {
            return ApiResponse.failure(500, "Database Error: ${e.message}", null)
        }
    }

    private ApiResponse<?> validate(ApplicantRequest request) {
        if (!request.firstName) return ApiResponse.failure(400, "First Name is required", null)
        if (!request.lastName)  return ApiResponse.failure(400, "Last Name is required", null)
        if (!request.email)     return ApiResponse.failure(400, "Email is required", null)
        if (!request.mobile)    return ApiResponse.failure(400, "Mobile number is required", null)

        if (!request.address) {
            return ApiResponse.failure(400, "Address details are missing", null)
        } else {
            if (!request.address.city)    return ApiResponse.failure(400, "City is required", null)
            if (!request.address.state)   return ApiResponse.failure(400, "State is required", null)
            if (!request.address.zipcode) return ApiResponse.failure(400, "Zipcode is required", null)
        }

        if (!request.financialDetails) {
            return ApiResponse.failure(400, "Financial details are missing", null)
        } else {
            if (request.financialDetails.annualIndividualIncome == null) {
                return ApiResponse.failure(400, "Annual Individual Income is required", null)
            }
            if (!request.financialDetails.identificationNumber) {
                return ApiResponse.failure(400, "Identification Number is required", null)
            }
        }

        return null
    }


    public ApiResponse<?> getLoanApplication(String loanId,String type)
    {

        ApplicantRequest request = applicantRequestRepo.findByLoanid(loanId)
        if(request != null)
            return ApiResponse.success(200,"SUCCESS",request);
        else
            return ApiResponse.failure(400,"ERROR",null)
    }


    ApiResponse<?> updateLoanApplication(String loanId,String type,ApplicantRequest request)
    {
        ApplicantRequest applicantRequest = applicantRequestRepo.findByLoanid(loanId)
        request.id = applicantRequest.id
        applicantRequestRepo.save(request)
        return ApiResponse.success(200,"SUCCESS",null)
    }

    ApiResponse<?> bankInfo(BankAccountRequest bankAccountRequest)
    {
        bankAccountRequestRepo.save(bankAccountRequest)
        return ApiResponse.success(200,"SUCCESS",[:])
    }

}