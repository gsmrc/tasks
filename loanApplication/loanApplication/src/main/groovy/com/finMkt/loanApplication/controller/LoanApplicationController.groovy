package com.finMkt.loanApplication.controller

import com.finMkt.loanApplication.model.LoanApplication
import com.finMkt.loanApplication.service.LoanApplicationService
import com.finMkt.loanApplication.utils.ApiResponse
import com.finMkt.loanApplication.utils.CreateResponseEntity
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/v1/pl")
class LoanApplicationController {

    @Autowired
    LoanApplicationService loanApplicationService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<?>> applyLoan(@RequestBody Map<String,Object> data)
    {
        return CreateResponseEntity.create(
                loanApplicationService.applyLoan(data)
        )
    }

    @GetMapping("/{loanId}")
    public ResponseEntity<ApiResponse<LoanApplication>> getLoanApplication(@PathVariable("loanId") String loanId )
    {
        return CreateResponseEntity.create(
                loanApplicationService.getLoanapplication(loanId)
        );
    }

    @PatchMapping("/{loanId}")
    public ResponseEntity<ApiResponse<String>> updateLenders(@PathVariable("loanId") String loanId ,@RequestBody Map<String,Object> data)
    {
        return CreateResponseEntity.create(
                loanApplicationService.updateLenders(loanId,data)
        )
    }

    @PutMapping("/{loanId}")
    public ResponseEntity<ApiResponse<?>> Updation(@PathVariable("loanId") String loanId,LoanApplication application)
    {
        return CreateResponseEntity.create(
                loanApplicationService.updation(loanId,application)
        )
    }
}
