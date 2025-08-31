package com.vrp.official.api_microservice.services;

import java.util.List;

import com.vrp.official.api_microservice.payload.SalesItemDto;
import com.vrp.official.api_microservice.payload.SalesItemResponse;

public interface SalesItemService {
	SalesItemDto createItem(String so_id,SalesItemDto itemData);
	
	List<SalesItemDto> getAllItems(String so_id);

	SalesItemDto getItem(String so_id, long item_id);
}
