package com.prod.travelu.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component  // Spring manages this as a bean so we can inject it anywhere
public class JwtUtil {

    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // How long the token is valid - 24 hours in milliseconds
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    // Called after successful login - builds and signs the token
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)              // who this token belongs to
                .setIssuedAt(new Date())         // when it was created
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(secretKey)             // sign with our secret key
                .compact();                      // build it into a string
    }

    // Called on every incoming request - pulls the email out of a valid token
    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }

    // Called to check the token hasn't expired
    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            // Any parsing or signature error means the token is invalid
            return false;
        }
    }

    // Internal helper - parses the token and returns its payload (claims)
    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)        // verify signature with same key
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
