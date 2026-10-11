package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.service.InternalJwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class InternalJwtServiceImpl implements InternalJwtService {
    public static final String SCHEDULER_ISSUER = "scheduler";

    @Value("${internal.jwt.max-lifetime}")
    private Duration maxLifetime;

    @Value("${internal.jwt.secret}")
    private String secretString;

    private SecretKey key;

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String parseToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .requireIssuer(SCHEDULER_ISSUER)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        Date exp = claims.getExpiration();

        if (exp == null) {
            throw new JwtException("Token must have expiration (exp)");
        }

        Duration remaining = Duration.between(Instant.now(), exp.toInstant());
        if (remaining.compareTo(maxLifetime) > 0) {
            throw new JwtException("Token lives too long: remaining=%s, max=%s"
                    .formatted(remaining, maxLifetime));
        }

        return claims.getSubject();
    }
}