package com.vrp.official.api_microservice;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ApiMicroserviceApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(ApiMicroserviceApplication.class, args);
	}

}
