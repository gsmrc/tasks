package com.finmkt.producerconsumer.controller

import com.finmkt.producerconsumer.model.LoanApplication
import com.finmkt.producerconsumer.service.LoanApplicationService
import com.finmkt.producerconsumer.utils.ApiResponse
import com.finmkt.producerconsumer.utils.CreateResponseEntity
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/loan")
class LoanApplicationController {

    @Autowired
    LoanApplicationService loanApplicationService

    @PostMapping("/apply")
    public ResponseEntity<ApiResponse<String>> apply(@RequestBody LoanApplication application)
    {
        return CreateResponseEntity.success(
                loanApplicationService.apply(application)
        );
    }

}
