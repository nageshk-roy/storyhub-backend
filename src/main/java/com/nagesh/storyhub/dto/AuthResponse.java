package com.nagesh.storyhub.dto;


public class AuthResponse {
	 public AuthResponse(String token2,String refreshtoken) {
		this.token=token2;
		this.refreshToken=refreshtoken;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	private String token;
	
	 private String refreshToken;
}
