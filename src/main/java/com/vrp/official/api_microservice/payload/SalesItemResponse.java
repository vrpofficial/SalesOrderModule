package com.vrp.official.api_microservice.payload;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesItemResponse {
	
	private int pageNo;
	private int PageSize;
	private Long totalRecords;
	private int totalPages;
	private Boolean last;
	private List<SalesItemDto> data;
	
}
