package com.vrp.official.api_microservice.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vrp.official.api_microservice.entities.user_roles;
import com.vrp.official.api_microservice.entities.users;
import com.vrp.official.api_microservice.exception.ResourceNotFoundException;
import com.vrp.official.api_microservice.payload.JwtAuthDto;
import com.vrp.official.api_microservice.payload.SignInDto;
import com.vrp.official.api_microservice.payload.SignUpDto;
import com.vrp.official.api_microservice.repository.UserRolesRepository;
import com.vrp.official.api_microservice.repository.UsersRepository;
import com.vrp.official.api_microservice.security.JwtTokenProvider;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
	
	@Autowired private AuthenticationManager authManager;
	@Autowired private UsersRepository usersRepo;
	@Autowired private UserRolesRepository rolesRepo;
	
	@Autowired private PasswordEncoder bCryptEncoder;
	
	@Autowired JwtTokenProvider tokenProvider;
	
	@PostMapping("/signin")
	public ResponseEntity<JwtAuthDto> loginAuthentication(@RequestBody SignInDto signInData){
		Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(
				signInData.getUsernameOrEmail(), 
				signInData.getPassword()));
		
		SecurityContextHolder.getContext().setAuthentication(auth);
		
		String token = tokenProvider.getJwtToken(auth);
		
		//return new ResponseEntity<>("Hi "+signInData.getUsernameOrEmail()+", You are logged in successfully",HttpStatus.OK);
		return ResponseEntity.ok(new JwtAuthDto(token));
	}
	
	@PostMapping("/signup")
	public ResponseEntity<?> signUpUser(@RequestBody SignUpDto signupData){
		
		if(usersRepo.existsByUsername(signupData.getUsername())) {
			return new ResponseEntity<>(signupData.getUsername()+" user already exists",HttpStatus.BAD_REQUEST);
		}
		
		if(usersRepo.existsByEmail(signupData.getEmail())) {
			return new ResponseEntity<>(signupData.getEmail()+" email already exists",HttpStatus.BAD_REQUEST);
		}
		
		users user = new users();
		user.setName(signupData.getName());
		user.setOrganization(signupData.getOrganization());
		user.setUsername(signupData.getUsername());
		user.setEmail(signupData.getEmail());
		user.setPassword(bCryptEncoder.encode(signupData.getPassword()));
		
		user_roles role = rolesRepo.findByName(signupData.getRole()).orElseThrow(
				() -> new ResourceNotFoundException("user_roles","name",signupData.getRole()));
		
		user.setRoles(Collections.singleton(role));
		usersRepo.save(user);
		
		return new ResponseEntity<>(signupData.getUsername()+" registered successfully",HttpStatus.OK);
		
	}
}
