package com.example.RestTest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.RestTest.entity.TransactionEntity;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long>{

	List<TransactionEntity> findBySenderAccountAndReceiverAccount(String senderAccount, String receiverAccount);
	List<TransactionEntity> findBySenderAccountOrReceiverAccountOrderByCreatedAtDesc(String sender, String receiver);
}
