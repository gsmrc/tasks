package com.finMkt.task3.controller

import com.finMkt.task3.model.Partner
import com.finMkt.task3.service.PartnerService
import com.finMkt.task3.utils.ApiResponse
import com.finMkt.task3.utils.CreateResponseEntity
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/v1/pl/zipcodes")
class PartnerController {

    @Autowired
    PartnerService partnerService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<String>> create(@RequestBody Partner partner)
    {
        ApiResponse<String> response = partnerService.create(partner);
        return CreateResponseEntity.create(response);

    }

    @PutMapping("/{referralPartner}")
    public ResponseEntity<ApiResponse<String>> updateZipCodes(@PathVariable(name="referralPartner") String referralPartner, @RequestBody Map<String,List<String>> zipcodes ){
        ApiResponse<String> response = partnerService.update(referralPartner, zipcodes);
        return CreateResponseEntity.create(response);
    }
}
