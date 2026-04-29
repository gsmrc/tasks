package Task1.Task1.serviceImpl

import Task1.Task1.model.ReferalPartner
import Task1.Task1.repo.PartnerRepo
import Task1.Task1.service.PartnerService
import Task1.Task1.utils.ApiResponse
import Task1.Task1.advice.ResourceNotFoundException
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class PartnerServiceImpl implements PartnerService {

    @Autowired
    PartnerRepo partnerRepo;


    @Override
    <T> ApiResponse<T> availability(Long code, String name) {

        ReferalPartner partner = partnerRepo.findByName(name);

        if(partner == null) {
            return ApiResponse.error("Partner Not found", 400);
        }
        else{
            List<Long> codes = partner.codes;

            if(codes.contains(code))
            {

                def data = [:]
                data["isServiceAvaliable"]=true;

                return ApiResponse.success("SUCCESS",data)
            }else{
                throw new ResourceNotFoundException("this Code is not Avaliable by this lender");
            }
        }

    }

    @Override
    def <T> ApiResponse<T> update(Map<String, List<Long>> codes,String name) {
        ReferalPartner partner = partnerRepo.findByName(name)
        if(partner == null)
        {
            throw new ResourceNotFoundException("Partner Not found")
        }
        else{
            List<Long> newcodes = codes.get("codes");
            partner.codes = newcodes
            partnerRepo.save(partner);

            return ApiResponse.success("SUCCESS","Sucessfully updated");
        }
    }
}