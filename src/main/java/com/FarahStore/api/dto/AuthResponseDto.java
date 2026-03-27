package com.FarahStore.api.dto;

import lombok.Data;

@Data
public class AuthResponseDto {
	private String AccessToken;
	private String TokenType = "Bearer ";
	
	public AuthResponseDto(String accessToken) {
		super();
		AccessToken = accessToken;
	}
	
	
}
