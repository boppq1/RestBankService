package com.example.RestTest.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {
	
	private long id;
	private String accountNumber;
	private BigDecimal balance;
	private String mem_id;
	

}
