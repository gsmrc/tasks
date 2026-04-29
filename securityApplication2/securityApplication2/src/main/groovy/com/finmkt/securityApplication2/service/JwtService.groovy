package com.finmkt.securityApplication2.service

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service

import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import java.security.NoSuchAlgorithmException
import java.util.function.Function

@Service
class JwtService {

    private String secretKey = ""

    JwtService() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256")
            SecretKey sk = keyGen.generateKey()
            secretKey = Base64.getEncoder().encodeToString(sk.getEncoded())
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e)
        }
    }

    String generateToken(String username) {
        Map<String, Object> claims = [:]
        Jwts.builder()
                .claims()
                .add(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .and()
                .signWith(getKey())
                .compact()
    }

    private SecretKey getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey)
        Keys.hmacShaKeyFor(keyBytes)
    }

    String extractUsername(String token) {
        extractClaim(token, Claims::getSubject)
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token)
        claimResolver.apply(claims)
    }

    private Claims extractAllClaims(String token) {
        Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
    }

    boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token)
        (username == userDetails.username && !isTokenExpired(token))
    }

    private boolean isTokenExpired(String token) {
        extractExpiration(token).before(new Date())
    }

    private Date extractExpiration(String token) {
        extractClaim(token, Claims::getExpiration)
    }
}