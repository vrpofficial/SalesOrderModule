package com.vrp.official.api_microservice.payload;

import lombok.Data;

@Data
public class SignInDto {
	private String usernameOrEmail;
	private String password;
}
