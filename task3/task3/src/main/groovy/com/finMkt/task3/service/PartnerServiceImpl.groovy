package com.finMkt.task3.service

import com.finMkt.task3.advice.InvalidDataException
import com.finMkt.task3.advice.ReferralPartnerNotFoundException
import com.finMkt.task3.model.Partner
import com.finMkt.task3.repo.PartnerRepo
import com.finMkt.task3.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service


@Service
class PartnerServiceImpl implements PartnerService{

    @Autowired
    private PartnerRepo partnerRepo;

    @Override
    ApiResponse<String> create(Partner partner1) {

        if(partner1.partner.trim().equals(""))
        {
            throw new InvalidDataException("ReferralPartner name  is empty");
        }

        partnerRepo.save(partner1);

        return ApiResponse.success("created Successfully",201);

    }


    ApiResponse<String> update(String referralPartnerName, List<String> newZipcodes) {
        if(referralPartnerName.trim().equals(""))
            throw new InvalidDataException("Referral name not available");

        Optional<Partner> referralPartner = partnerRepo.findByPartner(referralPartnerName);
        if(referralPartner.isEmpty())
            throw new ReferralPartnerNotFoundException("Referral Partner not found with the ID.")
       List<String> zipCodes =  referralPartner.get().getZipcodes()
        zipCodes.addAll(newZipCodes.toList());
        zipCodes = zipCodes.unique();
        partnerRepo.save(referralPartner.get())

        return ApiResponse.success("Updated Successfully", 200);

    }
}
