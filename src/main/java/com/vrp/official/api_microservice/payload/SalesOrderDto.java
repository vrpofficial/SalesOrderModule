package com.vrp.official.api_microservice.payload;

import java.math.BigDecimal;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.context.annotation.PropertySource;

import lombok.Data;

@Data
public class SalesOrderDto {
	
	private String so_id;
	
	@NotEmpty
	@Size(min = 3, message = "{payloadvalidator.salesorder.leadId.invalid}")
	private String lead_id;
	
	@NotEmpty
	private String emp_id;
	
	@NotEmpty
	private String cust_id;
	
	@NotNull
	private BigDecimal product_price;
	
	@NotEmpty
	private String order_type;
}
