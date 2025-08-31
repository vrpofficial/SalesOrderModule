package com.vrp.official.api_microservice.payload;

public class JwtAuthDto {
	
	private String accessToken;
	private String tokenType = "Bearer";
	
	public JwtAuthDto(String accessToken) {
		super();
		this.accessToken = accessToken;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}
	
}
