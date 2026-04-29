package com.finMkt.fin.controller

import com.finMkt.fin.model.ApplicantRequest
import com.finMkt.fin.model.BankAccountRequest
import com.finMkt.fin.service.ApplicantRequestService
import com.finMkt.fin.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class ApplicantRequestController {


    @Autowired
    ApplicantRequestService applicantRequestService

    @PostMapping("/v1/pl/{loanId}/applicants")
    public ResponseEntity<ApiResponse<?>> apply(
            @PathVariable("loanId") String loanId,
            @RequestBody ApplicantRequest request
    ) {
        var response = applicantRequestService.apply(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(201));
    }


    @GetMapping("/v1/pl/{loanId}/applicants")
    public ResponseEntity<ApiResponse<?>> getLoanApplication(@RequestParam("type")String type,@PathVariable("loanId")String loanId)
    {
        var response = applicantRequestService.getLoanApplication(loanId,type)
        return new ResponseEntity<ApiResponse<?>>(response,HttpStatusCode.valueOf(200))
    }

    @PutMapping("/v1/pl/{loanId}/applicants/{type}")
    public ResponseEntity<ApiResponse<?>> updateLoanApplication(@PathVariable("loanId") String loanId,@PathVariable("type") String type,@RequestBody ApplicantRequest request)
    {
        var response = applicantRequestService.updateLoanApplication(loanId,type,request);
        return new ResponseEntity<ApiResponse<?>>(response,HttpStatusCode.valueOf(200))

    }

    @PostMapping("/v1/pl/{loanId}/bank-info")
    public ResponseEntity<ApiResponse<?>> bankInfo(@RequestBody BankAccountRequest bankAccountRequest )
    {
        var response = applicantRequestService.bankInfo(bankAccountRequest);
        return new ResponseEntity<ApiResponse<?>>(response,HttpStatusCode.valueOf(201))
    }

}
