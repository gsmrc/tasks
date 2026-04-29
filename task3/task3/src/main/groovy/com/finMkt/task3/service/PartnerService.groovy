package com.finMkt.task3.service

import com.finMkt.task3.model.Partner
import com.finMkt.task3.utils.ApiResponse

interface PartnerService {

    ApiResponse<String> create(Partner partner);
    ApiResponse<String> update(String referralPartner, List<String> newZipCodes);
}
