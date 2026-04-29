package com.finMkt.finMkt_Task4.service

import com.finMkt.finMkt_Task4.model.ReferralPartner
import com.finMkt.finMkt_common.utils.ApiResponse
import org.springframework.http.ResponseEntity

interface LoanApplicationService {

    ApiResponse<?> create(ReferralPartner partner);
    ApiResponse<?> checkAvaliablity(String code,String partner)
    ApiResponse<?> updateZipcode(Map<String,List<String>>data,String referralpartner)
    ApiResponse<?> deleteZip(Map<String,Set<String>> data ,String referralpartner)
}
