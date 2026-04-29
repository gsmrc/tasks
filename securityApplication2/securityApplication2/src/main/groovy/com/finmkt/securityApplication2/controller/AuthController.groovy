package com.finmkt.securityApplication2.controller

import com.finmkt.securityApplication2.model.User
import com.finmkt.securityApplication2.service.JwtService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
class AuthController {

    @Autowired
    AuthenticationManager authenticationManager

    @Autowired
    PasswordEncoder passwordEncoder

    @Autowired
    JwtService jwtService

    @Autowired
    def userService

    @PostMapping("/register")
    def register(@RequestBody User user) {
        user.password = passwordEncoder.encode(user.password)
        def savedUser = userService.save(user)
        ResponseEntity.ok([message: "User registered successfully", id: savedUser.id])
    }

    @PostMapping("/login")
    def login(@RequestBody User loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username,
                        loginRequest.password
                )
        )

        String token = jwtService.generateToken(loginRequest.username)

        ResponseEntity.ok([
                message: "Login successful",
                token: token
        ])
    }
}