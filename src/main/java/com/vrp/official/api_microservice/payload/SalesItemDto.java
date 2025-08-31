package com.vrp.official.api_microservice.payload;

import lombok.Data;

@Data
public class SalesItemDto {
	private Long id;
	private String product_id;
	private String product_no;
	private int quantity;
}
