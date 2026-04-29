package Task1.Task1.controller

import Task1.Task1.model.ReferalPartner
import Task1.Task1.service.PartnerService
import Task1.Task1.utils.ApiResponse
import Task1.Task1.utils.ResponseUtils
import lombok.extern.slf4j.Slf4j
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@Slf4j
@RestController
@RequestMapping("/v1/pl/zipcodes")
class ReferalPartnerController {

    @Autowired
    PartnerService partnerService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<String>> create(@RequestBody ReferalPartner partner)
    {
        ApiResponse<String> response =partnerService.create(partner);
        return ResponseUtils.create(response)
    }

    @GetMapping("/availability")
    public ResponseEntity<ApiResponse<Object>> availability(
            @RequestParam(name = "code") Long code,
            @RequestParam(name = "referralPartner") String referralPartner) {

        ApiResponse<String> response = partnerService.availability(code, referralPartner)

        return ResponseUtils.create(response)
    }


    @PutMapping("/{referralPartner}")
    public <T> ResponseEntity<ApiResponse<T>> update(@RequestBody Map<String,List<Long>> codes,@PathVariable("referralPartner") String referralPartner)
    {
        ApiResponse<T> response =   partnerService.update(codes,referralPartner);

        return ResponseUtils.create(response);
    }

}
