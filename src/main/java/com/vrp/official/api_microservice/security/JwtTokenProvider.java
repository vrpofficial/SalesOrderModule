package com.vrp.official.api_microservice.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.vrp.official.api_microservice.exception.DataMisMatchException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;

@Component
public class JwtTokenProvider {
	
	@Value("${app.jwt-secret}")
	private String jwtSecret;
	
	@Value("${app.jwt-expiration}")
	private Long jwtExpiry;
	
	public String getJwtToken(Authentication auth) {
		
		String userName = auth.getName();
		Date currentDate = new Date();
		Date expiryDate = new Date(currentDate.getTime() + jwtExpiry);
		
		String token = Jwts.builder()
				.setSubject(userName)
				.setIssuedAt(currentDate)
				.setExpiration(expiryDate)
				.signWith(SignatureAlgorithm.HS512, jwtSecret)
				.compact();
		return token;
			
	}
	
	public String getBodyFromJwt(String token) {
		
		Claims claims = Jwts.parser()
				.setSigningKey(jwtSecret)
				.parseClaimsJws(token)
				.getBody();
		return claims.getSubject();
		
	}
	
	public boolean validateToken(String token) {
		
		try {
			Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
			return true;
		}catch (SignatureException e) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST, "Invalid JWT Signature.");
		}catch (MalformedJwtException e) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST, "Invalid JWT Token.");
		}catch (ExpiredJwtException e) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST, "Expired JWT Token.");
		}catch (UnsupportedJwtException e) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST, "Unsupported JWT Token.");
		}catch (IllegalArgumentException e) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST, "Jwt claims string is empty.");
		}
		
		
	}
}
