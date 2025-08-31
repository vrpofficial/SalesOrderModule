package com.vrp.official.api_microservice.payload;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesOrderResponse {
	
	private int pageNo;
	private int PageSize;
	private Long totalRecords;
	private int totalPages;
	private Boolean last;
	private List<SalesOrderDto> data;
	
}
