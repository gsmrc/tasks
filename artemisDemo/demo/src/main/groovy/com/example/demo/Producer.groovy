package com.example.demo

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jms.core.JmsTemplate
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class Producer {

    @Autowired
    JmsTemplate jmsTemplate

    @GetMapping("/broadcast")
    public String broadcast() {
        String message = "System Update: Version 2.0 is live!"

        jmsTemplate.convertAndSend("BROADCAST.TOPIC", message)

        return "Message broadcasted to the Topic!"
    }
}