package com.phoenix.Souq.util;

import com.phoenix.Souq.service.TokenService;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class TokenUtil {
    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;
    private final TokenService tokenService;

    public TokenUtil(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder, TokenService tokenService) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
        this.tokenService = tokenService;
    }

    public String generateJwt(String username,
                              String type,
                              Integer duration) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", username);
        claims.put("type", type);
        Instant now = Instant.now();
        Instant expiration = now.plusSeconds(duration);
        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
                .issuedAt(now)
                .expiresAt(expiration)
                .claim("username", username)
                .claim("type", type)
                .build();
        return jwtEncoder.encode(JwtEncoderParameters.from(claimsSet)).getTokenValue();
    }

    public String getUsernameFromJwt(String jwt) {
        Map<String, Object> claimsSet = jwtDecoder.decode(jwt).getClaims();
        return (String) claimsSet.get("username");
    }


    public String getTypeFromJwt(String jwt) {
        Map<String, Object> claimsSet = jwtDecoder.decode(jwt).getClaims();
        return (String) claimsSet.get("type");
    }

    public boolean isJwtValid(String jwt) {
        try {
            String username = getUsernameFromJwt(jwt);
            String type = getTypeFromJwt(jwt);
            if (Objects.isNull(username)) {
                return false;
            }
            return !isJwtExpired(jwt);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isJwtExpired(String jwt) {
        Map<String, Object> claimsSet = jwtDecoder.decode(jwt).getClaims();
        Instant expiration = (Instant) claimsSet.get("exp");
        return expiration.isBefore(Instant.now());
    }

    public boolean isJwtExist(String jwt) {
        String type = getTypeFromJwt(jwt);
        if (Objects.isNull(type)) {
            return false;
        }
        return tokenService.isTokenExist(type, jwt);
    }

    public void deleteJwt(String token) {
        Map<String, Object> claimsSet = jwtDecoder.decode(token).getClaims();
        tokenService.deleteByTypeAndToken(claimsSet.get("type").toString(), token);
    }

    public Object getEntityByToken(String token) {
        Map<String, Object> claimsSet = jwtDecoder.decode(token).getClaims();
        return tokenService.getEntityByTypeAndToken(claimsSet.get("type").toString(), token);
    }

    public void saveEntityByToken(String token, Object object) {
        Map<String, Object> claimsSet = jwtDecoder.decode(token).getClaims();
        tokenService.saveByTypeAndToken(claimsSet.get("type").toString(), token, object);
    }


    public void saveToken(String token, Object entity) {
        saveEntityByToken(token, entity);
    }
}
