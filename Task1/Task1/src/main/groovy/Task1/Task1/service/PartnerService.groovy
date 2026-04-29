package Task1.Task1.service

import Task1.Task1.model.ReferalPartner
import Task1.Task1.utils.ApiResponse

interface PartnerService {

    <T> ApiResponse<String> availability(Long code , String name);
    <T> ApiResponse<T> update(Map<String,List<Long>> codes,String referralPartner);
}
