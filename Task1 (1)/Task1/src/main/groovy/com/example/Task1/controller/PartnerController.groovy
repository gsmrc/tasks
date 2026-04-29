package com.example.Task1.controller

import com.example.Task1.model.ReferalPartner
import com.example.Task1.service.PartnerService
import com.example.Task1.utils.ApiResponse
import com.example.Task1.utils.CreateResponseEntity
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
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
class PartnerController {


    @Autowired
    PartnerService partnerService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<?>> createPartner(@RequestBody ReferalPartner partner)
    {
         ApiResponse<String> response = partnerService.createPartner(partner);
        new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }

    @GetMapping("/availability")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> checkAvail(
            @RequestParam("code") Long code,
            @RequestParam("referralPartner") String name
    ) {
        ApiResponse<Map<String, Boolean>> response = partnerService.checkAvail(code, name)
        return new ResponseEntity<>(response, HttpStatus.OK)
    }

    @PutMapping("/{referralPartner}")
    public ResponseEntity<ApiResponse<?>> updateCodes(@RequestBody Map<String,List<Long>> zipcodes,@PathVariable("referralPartner")String partner)
    {
        ApiResponse<?> response =partnerService.updateCodes(zipcodes,partner);
        return CreateResponseEntity.create(response)
    }


    @DeleteMapping("/{referralpartner}")
    public ResponseEntity<ApiResponse<?>> deletePartner(@PathVariable("referralpartner")String partner)
    {
        ApiResponse<?> response = partnerService.deletePartner(partner);

        return CreateResponseEntity.create(response);
    }

    @DeleteMapping("/")
}
