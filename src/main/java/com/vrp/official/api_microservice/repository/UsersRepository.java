package com.vrp.official.api_microservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vrp.official.api_microservice.entities.users;

public interface UsersRepository extends JpaRepository<users, Long>{
	//By Using JPA Criteria API
	Optional<users> findByEmail(String email);
	Optional<users> findByUsernameOrEmail(String username, String email);
	Optional<users> findByUsername(String username);
	
	Boolean existsByUsername(String username);
	Boolean existsByEmail(String email);
}
