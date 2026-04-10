package com.example.RestTest.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {
	
	private long id;
	private String senderAccount;
	private String receiverAccount;
	private String amount;
	private String type;
	private LocalDateTime createdAt;
	
}
