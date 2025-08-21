package com.micro_erp_backend.startup.config;

import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtConfig {

    private static final String SECRET_KEY = "uma-chave-secreta-com-mais-de-32-bytes-exemplo123!";

    private final long EXPIRATION_TIME = 1000 * 60 * 15;

    public String generateToken(UsuarioEntity usuario) {

        Map<String, Object> claims = new HashMap<>();

        Set<String> roles = usuario.getRoles()
                .stream()
                .map(u -> u.getNome().toString())
                .collect(Collectors.toSet());

        claims.put("roles", roles);
        claims.put("email", usuario.getEmail());
        claims.put("nome", usuario.getNome());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(usuario.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                .compact();

    }


    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean isTokenValid(String token, UsuarioEntity userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getNome()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public Set<String> extractRoles(String token) {
        Claims claims = extractAllClaims(token);
        return new HashSet<>((List<String>) claims.get("roles"));
    }

}
