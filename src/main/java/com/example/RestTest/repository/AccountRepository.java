package com.example.RestTest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.RestTest.entity.AccountEntity;
import com.example.RestTest.entity.MemberEntity;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
	boolean existsByAccountNumber(String accountNumber);
	AccountEntity findByAccountNumber(String accountNumber);
	AccountEntity findByMember(MemberEntity member);
}
