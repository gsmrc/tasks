package com.example.demo.controller

import com.example.demo.model.User
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/test")
public class TestController {

   @GetMapping("/greet")
    public String greet()
   {
       return "Hello world";
   }

    @PostMapping("/create")
    public Map<String,String> create(@RequestBody Map<String,String> details)
    {
        return details;
    }

    @PostMapping("/user/create")
    public User createUser(@RequestBody User user)
    {
        return  user;
    }

    @PostMapping("/update")
    public User dummyUser(@RequestBody User user)
    {
        return user
    }
}