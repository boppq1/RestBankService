package com.example.RestTest.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.RestTest.dto.MemberDto;
import com.example.RestTest.entity.AccountEntity;
import com.example.RestTest.entity.MemberEntity;
import com.example.RestTest.entity.TransactionEntity;
import com.example.RestTest.jwt.JwtUtil;
import com.example.RestTest.repository.AccountRepository;
import com.example.RestTest.repository.MemberRepository;
import com.example.RestTest.repository.TransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberRepository memRepo;
	private final AccountRepository accRepo;
	private final BCryptPasswordEncoder pwEncoder;
	private final JwtUtil util;
	private final TransactionRepository traRepo;
	
	//entity -> Dto -> repository -> service 
	@Transactional
	public MemberEntity join(MemberDto memDto) {
		MemberEntity mem = new MemberEntity();
		
		mem.setUsername(memDto.getUsername());
		
		String newPw = pwEncoder.encode(memDto.getPassword());
		mem.setPassword(newPw);
		mem.setRole(MemberEntity.Role.MEMBER);
		mem.setName(memDto.getName());
		MemberEntity memSave = memRepo.save(mem);
		
		AccountEntity acc = new AccountEntity();
		acc.setMember(memSave);
		acc.setAccountNumber(createAccount());
		acc.setBalance(BigDecimal.ZERO);
		accRepo.save(acc);
		return memSave;
	}
	
	//랜덤 함수로 랜덤 계좌
	private String createAccount() {
		//JpaBoard에서 익명 만드는 함수 + uuid에서 숫자만 빼오기
	    String uuidDigits = UUID.randomUUID().toString().replaceAll("[^0-9]", "");
	    String suffix = uuidDigits.substring(0, 11);
	    
	    String accountNumber = "110" + suffix;

	    // 중복 체크
	    if(accRepo.existsByAccountNumber(accountNumber)) {
	        return createAccount();
	    }
	    return accountNumber;
	}

	//비밀번호는 암호화된 비밀번호임 그냥 비밀번호 들고오면 안 됨
	public String login(String username, String pw) {
		MemberEntity mem = memRepo.findByUsername(username);
		
		if(mem == null || !pwEncoder.matches(pw, mem.getPassword())) {
			throw new RuntimeException("로그인 실패");
		}
		return util.generateToken(mem.getUsername(), mem.getRole().name());
	}
	
	@Transactional
	public void deposit(String username, Long amount) {

		MemberEntity mem = memRepo.findByUsername(username);
		if (mem == null) {
            throw new RuntimeException("해당 회원을 찾을 수 없습니다.");
        }
		
		AccountEntity account = accRepo.findByMember(mem);
		if (account == null) {
            throw new RuntimeException("계좌가 존재하지 않습니다.");
        }
		
		BigDecimal nowBalance = account.getBalance();
		BigDecimal addBalance = BigDecimal.valueOf(amount);
		
		account.setBalance(nowBalance.add(addBalance));
	}
	
	@Transactional
	public void transfer(String username, String receiverAccountNumber, Long amount) {
		
		MemberEntity sender = memRepo.findByUsername(username);
		AccountEntity senderAcc = accRepo.findByMember(sender);
		
		AccountEntity receiverAcc = accRepo.findByAccountNumber(receiverAccountNumber);
		
		if(receiverAcc == null) {
			throw new RuntimeException("상대방 계좌가 없습니당");
		}
		
		BigDecimal sendAmount = BigDecimal.valueOf(amount);
		if(senderAcc.getBalance().compareTo(sendAmount) < 0) {
			throw new RuntimeException("잔액이 부족합니더");
		}
		senderAcc.setBalance(senderAcc.getBalance().subtract(sendAmount));
	
		receiverAcc.setBalance(senderAcc.getBalance().add(sendAmount));
		
		TransactionEntity trans = new TransactionEntity();
		trans.setSenderAccount(senderAcc.getAccountNumber());
		trans.setReceiverAccount(receiverAccountNumber);
		trans.setAmount(sendAmount);
		traRepo.save(trans);
	}
	
	public Map<String, Object> getMyAccountInfo(String username) {
	    MemberEntity mem = memRepo.findByUsername(username);
	    AccountEntity acc = accRepo.findByMember(mem);
	    
	    Map<String, Object> map = new HashMap<>();
	    map.put("accountNumber", acc.getAccountNumber());
	    map.put("name", mem.getName());
	    map.put("balance", acc.getBalance());
	    
	    return map;
	}
	
	@Transactional
	public List<TransactionEntity> getMyTransactions(String username) {
	    MemberEntity mem = memRepo.findByUsername(username);
	    AccountEntity acc = accRepo.findByMember(mem); 
	    return traRepo.findBySenderAccountOrReceiverAccountOrderByCreatedAtDesc(acc.getAccountNumber(), acc.getAccountNumber());
	}
	
	
	
	
}
