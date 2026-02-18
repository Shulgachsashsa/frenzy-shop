package shop.demo.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import shop.demo.entity.User;

@Component
public class JwtCore {
    @Value("${testing.app.secret}")
    private String secret;

    @Value("${testing.app.lifetime}")
    private int lifetime;

    public String generateToken(User user){
        return Jwts.builder()
            .setSubject(user.getUsername())
            .claim("role", user.getRoleUser())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + lifetime))
            .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
            .compact();
    }

    public String getNameFromJwt(String token) {
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))) 
            .build()
            .parseClaimsJws(token)
            .getBody();
        return claims.getSubject();
    }
}