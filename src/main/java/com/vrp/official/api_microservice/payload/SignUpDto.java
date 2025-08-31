package com.vrp.official.api_microservice.payload;

import lombok.Data;

@Data
public class SignUpDto {
	private String username;
	private String name;
	private String email;
	private String organization;
	private String password;
	private String role;
}
