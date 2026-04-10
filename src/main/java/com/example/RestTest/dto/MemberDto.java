package com.example.RestTest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDto {
	
	private long id;
	private String name;
	private String password;
	private String username;
	private String role;
	
	
}
