package com.vrp.official.api_microservice.services;

import com.vrp.official.api_microservice.payload.SalesOrderDto;
import com.vrp.official.api_microservice.payload.SalesOrderResponse;

public interface SalesOrderService {
	
	SalesOrderDto createOrder(SalesOrderDto salesOrderDto);
	
	SalesOrderResponse getAllOrders(int pageNo,int pageSize,String sortBy,String sortType);
}
