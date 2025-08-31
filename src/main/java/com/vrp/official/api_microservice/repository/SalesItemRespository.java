package com.vrp.official.api_microservice.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vrp.official.api_microservice.entities.sales_item;

public interface SalesItemRespository extends JpaRepository<sales_item, Long>{
	
	@Query(value = "SELECT * FROM sales_item WHERE so_id = ?1",nativeQuery = true)
	List<sales_item> findBySoId(String so_id);
}
