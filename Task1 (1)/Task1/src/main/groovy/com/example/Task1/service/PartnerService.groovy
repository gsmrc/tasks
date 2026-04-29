package com.example.Task1.service

import com.example.Task1.model.ReferalPartner
import com.example.Task1.utils.ApiResponse

interface PartnerService {
    ApiResponse<String> createPartner(ReferalPartner partner);
    ApiResponse<Map<String,Boolean>> checkAvail(Long code,String name);

    ApiResponse<?> updateCodes(Map<String,List<Long>> codes,String partner);

    ApiResponse<?> deletePartner(String partnername);
}