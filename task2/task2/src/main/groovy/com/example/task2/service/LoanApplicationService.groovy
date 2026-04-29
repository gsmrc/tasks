package com.example.task2.service

import com.example.task2.model.LoanApplication
import com.example.task2.model.LoanApplicationDTO
import com.example.task2.utils.ApiResponse

interface LoanApplicationService {

    ApiResponse<?> applyLoan(LoanApplication application);

    ApiResponse<LoanApplicationDTO> getStatus(String loanId);
    ApiResponse<LoanApplicationDTO> updateStatus(String loanId);
    ApiResponse<LoanApplicationDTO> updation(LoanApplicationDTO applicationDTO,String loanId);
}