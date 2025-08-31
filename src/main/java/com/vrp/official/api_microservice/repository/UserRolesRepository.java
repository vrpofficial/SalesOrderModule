package com.vrp.official.api_microservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vrp.official.api_microservice.entities.user_roles;

public interface UserRolesRepository extends JpaRepository<user_roles, Long>{
	Optional<user_roles> findByName(String name);
}
