package com.example.Task1.service

import com.example.Task1.advice.PartnerNotFoundException
import com.example.Task1.model.ReferalPartner
import com.example.Task1.repo.PartnerRepo
import com.example.Task1.utils.ApiResponse
import jakarta.servlet.http.Part
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.ExceptionHandler


@Service
class PartnerServiceImpl implements PartnerService{

    @Autowired
    PartnerRepo partnerRepo;

    @Override
    ApiResponse<String> createPartner(ReferalPartner partner) {
        partnerRepo.save(partner);
        return ApiResponse.success("SUCCESS",200,null);
    }

    @Override
    ApiResponse<Map<String, Boolean>> checkAvail(Long code, String name) {
        if (code == null || code <= 0 || name == null || name.trim().isEmpty()) {
            throw new PartnerNotFoundException("Invalid input parameters")
        }

        ReferalPartner partner = partnerRepo.findByPartner(name)

        if (partner == null) {
            throw new PartnerNotFoundException("Partner '${name}' not found")
        }

        Map<String, Boolean> serviceResult = new HashMap<>()
        List<Long> codes = partner.zipcodes ?: []

        serviceResult.put("isServiceAvailable", codes.contains(code))

        return ApiResponse.success("SUCCESS", 200, serviceResult)
    }

    @Override
    ApiResponse<?> updateCodes(Map<String, List<Long>> codes, String partnerName) {

        ReferalPartner partner = partnerRepo.findByPartner(partnerName)

        if (partner == null) {
            throw new PartnerNotFoundException("Partner Not found: " + partnerName)
        } else {
            partner.zipcodes = codes.get("zipcodes")

            partnerRepo.save(partner)

            return ApiResponse.success("SUCCESS", 200, null)
        }
    }

    @Override
    ApiResponse<?> deletePartner(String partnername) {


        ReferalPartner partner = partnerRepo.findByPartner(partnername);

        if(partner == null)
        {
            throw new PartnerNotFoundException("Partner Not found for delete..!");
        }

        partnerRepo.deleteById(partner.id)

        return ApiResponse.success("deleted Successfully",200,null);
    }
}
