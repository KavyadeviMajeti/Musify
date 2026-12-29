package com.kavya.musify_api.util;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generateToken(UserDetails userDetails, String role){
        Map<String,Object> claims=new HashMap<>();
        claims.put("role",role);
        return createToken(claims,userDetails.getUsername());
    }

    public String createToken(Map<String,Object> claims,String email){

           return Jwts.builder()
                    .claims(claims)
                    .subject(email)
                    .issuedAt(new Date(System.currentTimeMillis()))//returns the current time in milliseconds
                    .expiration(new Date(System.currentTimeMillis()+expiration))//form that curr ms to expiration amoutn of ms wait
                     .signWith(getSigningKey())
                    .compact();
    }

    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }


    public String extractEmail(String jwtToken) {
        return extractClaims(jwtToken ,Claims::getSubject);//here payload->subject ->Stores email address form user
    }

    public <T> T extractClaims(String token, Function<Claims,T> claimsResolver){
        final Claims claims=extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validateToken(String jwtToken,UserDetails userDetails){
        final String email=extractEmail(jwtToken);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(jwtToken));
        //token is valid if email in database and in sended request are same && token should not be expired
    }

    private boolean isTokenExpired(String jwtToken) {
        return extractExpiration(jwtToken).before(new Date());
        //If expiration time in msec is  LESSTHAN / BEFRORE current Date in msec then token is expired. so  isTokenExpired  returns true ie Token is INACTIVE.
        //else isTokenExpired retuns false=>ie Token is ACTIVE

    }

    private Date extractExpiration(String jwtToken) {
        return extractClaims(jwtToken,Claims::getExpiration);
    }


}
