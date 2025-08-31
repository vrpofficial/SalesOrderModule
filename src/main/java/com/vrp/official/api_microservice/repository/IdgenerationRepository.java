package com.vrp.official.api_microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vrp.official.api_microservice.entities.entity_idgeneration;

public interface IdgenerationRepository extends JpaRepository<entity_idgeneration, String>{
	
}
