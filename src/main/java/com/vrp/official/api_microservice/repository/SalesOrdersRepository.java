package com.vrp.official.api_microservice.repository;

import com.vrp.official.api_microservice.entities.sales_orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesOrdersRepository extends JpaRepository<sales_orders, String>{
	
}
