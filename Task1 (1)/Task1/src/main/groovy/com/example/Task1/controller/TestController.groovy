package com.example.Task1.controller

import com.example.Task1.advice.PartnerNotFoundException
import com.example.Task1.utils.ApiResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RequestMapping("/test")
@RestController
class TestController {

    @GetMapping("")
    public <T> ResponseEntity<ApiResponse<T>> test()
    {
        if(true)
        {
            throw new PartnerNotFoundException("Partner Not found with this name");
        }
        ApiResponse<String> response = ApiResponse.success("SUCCESS",200,"Every thing is done fine");
        return ResponseEntity.ok(response);

    }
}
