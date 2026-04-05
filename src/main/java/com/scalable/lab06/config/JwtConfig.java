package com.scalable.lab06.config;

import org.springframework.stereotype.Component;

@Component
public class JwtConfig {

    // TODO: Use @Value("${jwt.secret}") to inject the JWT secret
    private String secret;

    // TODO: Use @Value("${jwt.expiration}") to inject the JWT expiration time
    private long expiration;

    // TODO: Add getter for secret
    // public String getSecret() { ... }

    // TODO: Add getter for expiration
    // public long getExpiration() { ... }
}
