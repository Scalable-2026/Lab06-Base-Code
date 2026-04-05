package com.scalable.lab06.service;

import com.scalable.lab06.config.JwtConfig;
import com.scalable.lab06.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private final JwtConfig jwtConfig;

    public JwtService(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    // TODO: Implement generateToken(User user)
    // Build a JWT with:
    //   - subject = user.getEmail()
    //   - claim("role", user.getRole().name())
    //   - issuedAt = new Date()
    //   - expiration = new Date(System.currentTimeMillis() + jwtConfig.getExpiration())
    //   - signWith(getSigningKey())
    // Return the compact token string

    // TODO: Implement extractUsername(String token)
    // Extract the subject (email) from the token claims
    // Return extractClaims(token).getSubject()

    // TODO: Implement isTokenValid(String token)
    // Try to parse the token using extractClaims(token)
    // Return true if successful, false if any JwtException is thrown

    // TODO: Implement extractClaims(String token)
    // Use: Jwts.parser()
    //          .verifyWith(getSigningKey())
    //          .build()
    //          .parseSignedClaims(token)
    //          .getPayload()
    // Return the Claims object

    // TODO: Implement getSigningKey()
    // byte[] keyBytes = Decoders.BASE64.decode(jwtConfig.getSecret());
    // return Keys.hmacShaKeyFor(keyBytes);
}
