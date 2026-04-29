package com.finMkt.finMkt_Task4.controller

import com.finMkt.finMkt_Task4.model.Application
import com.finMkt.finMkt_Task4.service.ApplicationService
import com.finMkt.finMkt_common.dto.ApplicationDto
import com.finMkt.finMkt_common.utils.ApiResponse
import com.finMkt.finMkt_common.utils.CreateResponseEntity
import org.apache.catalina.connector.Response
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
class ApplicationController {

    @Autowired
    ApplicationService applicationService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<Map<String,String>>> applyLoan(@RequestBody ApplicationDto applicationDto)
    {
            return CreateResponseEntity.success(
                    applicationService.applyLoan(applicationDto)
            );
    }

    @GetMapping("/{loanid}")
    public ResponseEntity<ApiResponse<?>> getApplication(@PathVariable("loanid") String loanid)
    {
        return CreateResponseEntity.success(
                applicationService.getApplication(loanid)
        );
    }

    @PatchMapping("/{loanid}")
    public ResponseEntity<ApiResponse<?>> updateLenders(@RequestBody Map<String,Object> data,@PathVariable("loanid") String loanid)
    {
        return CreateResponseEntity.success(
                applicationService.updateLenders(data,loanid)
        )
    }

    @PutMapping("/{loanid}")
    public ResponseEntity<ApiResponse<?>> updateApplication(@PathVariable("loanid")String loanid,@RequestBody Application application)
    {
        return CreateResponseEntity.success(
                applicationService.updateApplication(application,loanid)
        );
    }
}
