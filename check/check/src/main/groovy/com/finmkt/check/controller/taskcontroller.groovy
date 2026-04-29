package com.finmkt.check.controller

import com.finmkt.check.service.Taskservice
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController


@RestController
class taskcontroller {

    @Autowired
    Taskservice taskservice;

    @GetMapping("/v1/{id}/{email}")
    public ResponseEntity<String> getTask(@PathVariable("id")String id,@PathVariable("email")String email)
    {

    }


}
