package com.finMkt.finMkt_Task4.ServiceImpl

import com.finMkt.finMkt_Task4.Repo.LoanApplicationRepo
import com.finMkt.finMkt_Task4.model.ReferralPartner
import com.finMkt.finMkt_Task4.service.LoanApplicationService
import com.finMkt.finMkt_common.advice.InvalidDataException
import com.finMkt.finMkt_common.advice.UserAlreadyExists
import com.finMkt.finMkt_common.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service


@Service
class LoanApplicationServiceImpl implements LoanApplicationService{

    @Autowired
    LoanApplicationRepo loanApplicationRepo;
    @Override
    ApiResponse<?> create(ReferralPartner partner) {

        if(loanApplicationRepo.existsByPartner(partner.partner))
        {
            throw new UserAlreadyExists("Partner already registered here")
        }

        if(partner.partner.trim().equals(""))
        {
            throw new InvalidDataException("Partner name is not found give the partner name");
        }
        if(!partner.zipcodes)
        {
            throw new InvalidDataException("Zipcodes are there plese mention the Zipcodes")
        }

        loanApplicationRepo.save(partner);

        return ApiResponse.success(null);

    }

    @Override
    ApiResponse<?> checkAvaliablity(String code, String partner) {

        if(partner.trim().equals(""))
        {
            throw new InvalidDataException("plese give the partner name")
        }
        if(!loanApplicationRepo.existsByPartner(partner))
        {
            throw new UserAlreadyExists("Partner Not Found")
        }

        ReferralPartner  referralPartner = loanApplicationRepo.findByPartner(partner);

        if(!referralPartner.zipcodes.contains(code))
        {
            throw new InvalidDataException("offer is not Avaliable for this partner")
        }

        Map<String,Boolean> data = new HashMap<>()
        data.put("isServiceAvaliable",true)
        return ApiResponse.success(data);
    }

    @Override
    ApiResponse<?> updateZipcode(Map<String, List<String>> data, String referralpartner) {
        if(referralpartner.trim().equals(""))
        {
            throw new InvalidDataException("Parter name is null")
        }
        ReferralPartner partner = loanApplicationRepo.findByPartner(referralpartner);

        partner.zipcodes = data.get("zipcodes")
        loanApplicationRepo.save(partner);

        return ApiResponse.success(null);
    }

    @Override
    ApiResponse<?> deleteZip(Map<String, Set<String>> data, String referralpartner) {

        if(referralpartner.trim().equals(""))
        {
            throw  new InvalidDataException("Partner not found")
        }

        ReferralPartner partner = loanApplicationRepo.findByPartner(referralpartner);
        Set<String> zipcodes = partner.zipcodes;
        zipcodes.removeAll(data.get("zipcodes"))
        loanApplicationRepo.save(partner)

        return ApiResponse.success(null);
    }
}
