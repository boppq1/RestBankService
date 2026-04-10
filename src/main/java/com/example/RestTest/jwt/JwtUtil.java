package com.example.RestTest.jwt;

import java.nio.charset.StandardCharsets;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {

	private final SecretKey key;
	private final long exp;

	public JwtUtil(@Value("${jwt.secret}") String secret,
					@Value("${jwt.expiration}") long exp) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.exp = exp;
	}
	
	//토큰 생성
	public String generateToken(String username, String role) {
		return Jwts.builder()
				.subject(username)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + exp))
				.signWith(key)
				.compact();
	}
	
	//유효성 검사
		public boolean isValid(String token) {
			
			try {
				parseToken(token);
				return true;
			}catch(JwtException | IllegalArgumentException e) {
				return false;
			}
			
		}
	
	//토큰 파싱
		public Claims parseToken(String token) {
			return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
		}
	
	//username 꺼내기
	public String getUsername(String token) {
		return parseToken(token).getSubject();
	}
	
	//Claims에서 role 꺼내기
		public String getRole(String token) {
			return parseToken(token).get("role", String.class);
		}

}
