package com.finmkt.securityApplication.controller

import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/public")
    public String publicApi() {
        return "PUBLIC API WORKS";
    }

    @GetMapping("/secure")
    public String secureApi(@AuthenticationPrincipal org.springframework.security.oauth2.jwt.Jwt jwt) {
        return "SECURE API WORKS | User: " + jwt.getSubject();
    }
}