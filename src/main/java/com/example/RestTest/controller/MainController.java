package com.example.RestTest.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.RestTest.dto.MemberDto;
import com.example.RestTest.entity.MemberEntity;
import com.example.RestTest.service.MemberService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {

	private final MemberService memSer;

	@GetMapping("/joinForm")
	public String joinForm() {
		return "joinForm";
	}

	@GetMapping("/loginForm")
	public String loginForm() {
		return "loginForm";
	}

	@GetMapping("/announcement")
	public String announcement() {
		return "announcement";
	}

	@PostMapping("/join")
	@ResponseBody
	public MemberEntity join(@RequestBody MemberDto memDto) {
		return memSer.join(memDto);
	}

	@PostMapping("/login")
	@ResponseBody
	public ResponseEntity<Map<String, String>> login(@RequestBody MemberDto dto, HttpServletResponse response) {
	    System.out.println("ID: " + dto.getUsername()); // 💡 로그 1
	    String token = memSer.login(dto.getUsername(), dto.getPassword());
	    System.out.println("Token: " + token);          // 💡 로그 2
	    
	    if (token == null) {
	        return ResponseEntity.status(401).build(); // 실패 시 401
	    }
	    
	    response.setHeader("Authorization", "Bearer " + token);
	    return ResponseEntity.ok(Map.of("accessToken", token));
	}
	

	@GetMapping("/banking/depositAuth")
	@ResponseBody
	public String depositAuth() { return "ok"; }

	@GetMapping("/api/banking/depositPage")
	public String depositPage() { return "deposit"; }
	
	@GetMapping("/banking/transferAuth")
	@ResponseBody
	public String transferAuth() { return "ok"; }
	
	@GetMapping("/api/banking/transferPage")
	public String transferPage() {
		return "transfer";
	}
	
	@GetMapping("/banking/checkPageAuth")
	@ResponseBody
	public String checkPageAuth() {
		return "ok";
	}
	
	@GetMapping("/api/banking/checkPage")
	public String checkPage() {
		return "checkPage";
	}
	
	
}
