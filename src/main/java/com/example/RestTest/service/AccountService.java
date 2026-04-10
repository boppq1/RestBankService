package com.example.RestTest.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.RestTest.entity.AccountEntity;
import com.example.RestTest.entity.TransactionEntity;
import com.example.RestTest.repository.AccountRepository;
import com.example.RestTest.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

	private final AccountRepository accRepo;
	private final TransactionRepository traRepo;

	public List<TransactionEntity> result(String accountNumber) {

		return traRepo.findBySenderAccountAndReceiverAccount(accountNumber, accountNumber);
	}
}
