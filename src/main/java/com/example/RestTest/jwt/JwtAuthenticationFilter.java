package com.example.RestTest.jwt;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.RestTest.jwt.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	private final JwtUtil util;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String header = request.getHeader("Authorization");
		if(header == null || !header.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			System.out.println("=====000000000=============");
			return;
		}
		System.out.println("==================");
		
		String token = header.substring(7);
		if(!util.isValid(token)) {
			filterChain.doFilter(request, response);
			System.out.println("======111111111============");
			return;
		}
		System.out.println("=========22222=========");
		
		
		String username = util.getUsername(token);
		String role = util.getRole(token);
		List<GrantedAuthority> auth = List.of(new SimpleGrantedAuthority("ROLE_" + role));
		UsernamePasswordAuthenticationToken authen = new UsernamePasswordAuthenticationToken(username, null, auth);
		System.out.println("현재 유저 권한: " + authen.getAuthorities()); // 👈 이거 추가!
		SecurityContextHolder.getContext().setAuthentication(authen);
		filterChain.doFilter(request, response);
	
	}

	
	
	
	
}
