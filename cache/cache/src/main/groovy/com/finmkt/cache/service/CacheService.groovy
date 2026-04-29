package com.finmkt.cache.service

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Service

@Service
class CacheService {

    @Autowired
    StringRedisTemplate redisTemplate

     void put(String key,String data){
         redisTemplate.opsForValue().set(key,data);
     }
}