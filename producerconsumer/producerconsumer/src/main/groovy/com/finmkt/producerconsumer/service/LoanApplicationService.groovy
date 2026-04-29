package com.finmkt.producerconsumer.service

import com.finmkt.producerconsumer.model.LoanApplication
import com.finmkt.producerconsumer.utils.ApiResponse

interface LoanApplicationService {

    ApiResponse<String> apply(LoanApplication application);

}
