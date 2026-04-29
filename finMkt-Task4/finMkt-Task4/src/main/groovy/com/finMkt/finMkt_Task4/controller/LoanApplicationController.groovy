package com.finMkt.finMkt_Task4.controller

import com.finMkt.finMkt_Task4.model.ReferralPartner
import com.finMkt.finMkt_Task4.service.LoanApplicationService
import com.finMkt.finMkt_common.utils.ApiResponse
import com.finMkt.finMkt_common.utils.CreateResponseEntity
import org.apache.coyote.Response
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/pl/zipcodes")
class LoanApplicationController {

    @Autowired
    LoanApplicationService loanApplicationService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<?>> create(@RequestBody ReferralPartner partner)
    {
        return CreateResponseEntity.success(
                loanApplicationService.create(partner)
        );
    }

    @GetMapping("/availability")
    public ResponseEntity<ApiResponse<?>> checkAvaliablity(@RequestParam("code") String code , @RequestParam("referralPartner") String referralPartner)
    {
        return CreateResponseEntity.create(
                loanApplicationService.checkAvaliablity(code,referralPartner)
        );
    }

    @PutMapping("/{referralpartner}")
    public ResponseEntity<ApiResponse<?>> updateZipcode(@RequestBody Map<String,List<String>> data, @PathVariable("referralpartner") String referralpartner )
    {
        return CreateResponseEntity.success(
                loanApplicationService.updateZipcode(data,referralpartner)
        )
    }

    @DeleteMapping("/{referralpartner}")
    public ResponseEntity<ApiResponse<?>> deleteZip(@RequestBody Map<String,Set<String>> data,@PathVariable("referralpartner") String referralpartner)
    {
        return  CreateResponseEntity.success(
                loanApplicationService.deleteZip(data,referralpartner)
        )
    }

}
