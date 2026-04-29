package com.finMkt.finMkt_Task4.service

import com.finMkt.finMkt_Task4.model.Application
import com.finMkt.finMkt_common.dto.ApplicationDto
import com.finMkt.finMkt_common.utils.ApiResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RequestBody

interface ApplicationService {
    ApiResponse<Map<String, String>> applyLoan(@RequestBody ApplicationDto applicationDto);
    ApiResponse<?> getApplication(String loanid);
    ApiResponse<?> updateLenders(Map<String,Object> data,String loanid);
    ApiResponse<?> updateApplication(Application application,String loanid);
}