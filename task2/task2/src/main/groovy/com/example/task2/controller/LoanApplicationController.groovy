package com.example.task2.controller

import com.example.task2.model.LoanApplication
import com.example.task2.model.LoanApplicationDTO
import com.example.task2.repo.LoanApplicationDtoRepo
import com.example.task2.service.LoanApplicationService
import com.example.task2.utils.ApiResponse
import com.example.task2.utils.CreateResponseEntity
import org.apache.coyote.Response
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.AutoConfigureOrder
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController


@RestController
class LoanApplicationController {

    @Autowired
    LoanApplicationService loanApplicationService;

    @PostMapping("/v1/pl")
    public ResponseEntity<ApiResponse<?>> applyLoan(@RequestBody LoanApplication application)
    {
        return CreateResponseEntity.create(
                loanApplicationService.applyLoan(application)
        );
    }

    @GetMapping("/v1/pl/{loanId}")
    public ResponseEntity<ApiResponse<LoanApplicationDTO>> getStatus(@PathVariable("loanId") String loanId)
    {
        return CreateResponseEntity.create(
                loanApplicationService.getStatus(loanId)
        );
    }

    @PatchMapping("/v1/pl/{loanId}")
    public ResponseEntity<ApiResponse<LoanApplicationDTO>> updateStatus(@PathVariable("loanId") String loanID)
    {
        return CreateResponseEntity.create(
                loanApplicationService.updateStatus(loanID)
        );
    }

    @PutMapping("/v1/pl/{loanId}")
    public ResponseEntity<ApiResponse<LoanApplicationDTO>> updation(@RequestBody LoanApplicationDTO applicationDTO,@PathVariable("loanId") String loanId)
    {
        return CreateResponseEntity.create(
                loanApplicationService.updation(applicationDTO,loanId)
        );
    }
}
