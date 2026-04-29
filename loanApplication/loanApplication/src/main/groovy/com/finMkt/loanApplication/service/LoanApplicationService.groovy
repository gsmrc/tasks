package com.finMkt.loanApplication.service

import com.finMkt.loanApplication.model.LoanApplication
import com.finMkt.loanApplication.utils.ApiResponse
import org.springframework.web.bind.annotation.RequestBody

interface LoanApplicationService {

    ApiResponse<?> applyLoan(Map<String,Object> data);

    ApiResponse<?> getLoanapplication(String loanId);

    ApiResponse<String> updateLenders(String loanId, Map<String,Object> data);

    ApiResponse<?> updation(String loanId,LoanApplication application);

}