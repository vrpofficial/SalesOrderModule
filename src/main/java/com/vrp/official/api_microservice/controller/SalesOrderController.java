package com.vrp.official.api_microservice.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vrp.official.api_microservice.payload.SalesOrderDto;
import com.vrp.official.api_microservice.payload.SalesOrderResponse;
import com.vrp.official.api_microservice.services.SalesOrderService;
import com.vrp.official.api_microservice.utils.Constants;

@RestController
@RequestMapping("/api/sales")
@Validated
public class SalesOrderController {
	
	private SalesOrderService soService;

	public SalesOrderController(SalesOrderService soService) {
		this.soService = soService;
	}
	
	@PreAuthorize("hasAuthority('ADMIN')")
	@PostMapping
	public ResponseEntity<SalesOrderDto> CreateOrder(@RequestBody @Valid SalesOrderDto soDto){
		return new ResponseEntity<>(soService.createOrder(soDto),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<SalesOrderResponse> getAllOrders(
			@RequestParam(value = "pageNo", defaultValue = Constants.DEFAULT_PAGE_NO, required = false) int pageNo,
			@RequestParam(value = "pageSize", defaultValue = Constants.DEFAULT_PAGE_SIZE, required = false) int pageSize,
			@RequestParam(value = "sortBy", defaultValue = Constants.DEFAULT_SORTBY, required = false) String sortBy,
			@RequestParam(value = "sortType", defaultValue = Constants.DEFAULT_SORT_TYPE, required = false) String sortType
			){
		return new ResponseEntity<>(soService.getAllOrders(pageNo,pageSize,sortBy,sortType),HttpStatus.OK);
	}
}
