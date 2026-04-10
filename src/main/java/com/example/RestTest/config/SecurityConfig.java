package com.example.RestTest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.RestTest.jwt.JwtAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtAuthenticationFilter authFilter;
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		//세션 사용 X
		http.sessionManagement(session ->
					session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		//CSRF ㄴㄴ
		http.csrf(csrf -> csrf.disable());
		
		//기본 로그인 폼 사용 X
		http.formLogin(form -> form.disable());
		http.httpBasic(AbstractHttpConfigurer::disable);
		
		http.authorizeHttpRequests((auth) -> auth
				.requestMatchers("/", "/index", "/loginForm", "/joinForm", "/announcement").permitAll()
				.requestMatchers("/join", "/login").permitAll()
	            .requestMatchers("/banking/depositAuth", "/banking/transferAuth", "/banking/checkPageAuth").hasRole("MEMBER")
	            .requestMatchers("/api/banking/depositPage", "/api/banking/transferPage", "/api/banking/checkPage").permitAll()
	            .requestMatchers(HttpMethod.POST, "/api/banking/**").hasRole("MEMBER")
	            .requestMatchers(HttpMethod.GET, "/api/banking/**").hasRole("MEMBER")
				.requestMatchers("/api/admin/**").hasRole("ADMIN")
				.anyRequest().authenticated()
				);
		
		http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
	
}
