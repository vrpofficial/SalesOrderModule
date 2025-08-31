package com.vrp.official.api_microservice.security;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vrp.official.api_microservice.entities.user_roles;
import com.vrp.official.api_microservice.entities.users;
import com.vrp.official.api_microservice.repository.UsersRepository;

@Service
public class CustomUserService implements UserDetailsService{
	
	private UsersRepository userRepo;
	@Autowired private PasswordEncoder bCryptEncoder;
	
	public CustomUserService(UsersRepository userRepo) {
		this.userRepo = userRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		users user = userRepo.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail).orElseThrow(
				() -> new UsernameNotFoundException("User not found with username or Email:" + usernameOrEmail));
		
//		if(user.getPassword().equals(bCryptEncoder.encode(usernameOrEmail))) {
//			
//		}
		
		return new User(user.getUsername(),user.getPassword(), mapRolesToAuthorities(user.getRoles()));
	}
	
	private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Set<user_roles> roles){
		return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
	}
}
