package com.example.RestTest.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.RestTest.dto.MemberDto;
import com.example.RestTest.entity.TransactionEntity;
import com.example.RestTest.service.AccountService;
import com.example.RestTest.service.MemberService;import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/banking")
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memSer;
	private final AccountService accSer;

	@PostMapping("/deposit")
	@ResponseBody
	public ResponseEntity<Map<String, String>> deposit(@RequestBody Map<String, String> amount) {
	    String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Long balance = Long.parseLong(amount.get("amount"));
		memSer.deposit(username, balance);
		
		String money = amount.get("amount");
		return ResponseEntity.ok(amount);
	}
	
	@PostMapping("/transfer")
	@ResponseBody
	public ResponseEntity<String> transfer(@RequestBody Map<String, String> amount) {
		
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		String receiver = amount.get("receiverAccount");
		
		System.out.println("송금 시도 유저: " + username);
	    System.out.println("넘어온 상대방 계좌번호: [" + receiver + "]");

	    Long balance = Long.parseLong(amount.get("amount"));
		memSer.transfer(username, receiver, balance);
		return ResponseEntity.ok(amount + "원 송금했습니당");
	}
	
	@GetMapping("/check")
	public ResponseEntity<Map<String, Object>> check() {
	    String username = SecurityContextHolder.getContext().getAuthentication().getName();
	    Map<String, Object> result = memSer.getMyAccountInfo(username);
	    return ResponseEntity.ok(result);
	}
	
	@GetMapping("/transactions")
	public ResponseEntity<List<TransactionEntity>> getTransactions() {
	    String username = SecurityContextHolder.getContext().getAuthentication().getName();
	    List<TransactionEntity> list = memSer.getMyTransactions(username);
	    return ResponseEntity.ok(list);
	}
	
}
