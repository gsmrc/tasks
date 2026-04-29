package com.finmkt.cache.controller

import com.finmkt.cache.service.CacheService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class CacheController {

    @Autowired
    CacheService cacheService

   @PostMapping("/create")
   public String create(@RequestBody Map<String,String> data)
   {
       String key =
   }
}