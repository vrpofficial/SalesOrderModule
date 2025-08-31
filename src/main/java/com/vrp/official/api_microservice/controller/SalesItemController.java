package com.vrp.official.api_microservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vrp.official.api_microservice.payload.SalesItemDto;
import com.vrp.official.api_microservice.payload.SalesItemResponse;
import com.vrp.official.api_microservice.payload.SalesOrderResponse;
import com.vrp.official.api_microservice.services.SalesItemService;
import com.vrp.official.api_microservice.services.SalesOrderService;
import com.vrp.official.api_microservice.utils.Constants;

@RestController
@RequestMapping("/api/")
public class SalesItemController {
	
	private SalesItemService ItemService;

	public SalesItemController(SalesItemService ItemService) {
		this.ItemService = ItemService;
	}
	
	@PostMapping("/sales/{soId}/items")
	public ResponseEntity<SalesItemDto> createItem(
			@PathVariable(value = "soId") String so_id, 
			@RequestBody SalesItemDto itemDto){
		
		return new ResponseEntity<>(ItemService.createItem(so_id, itemDto), HttpStatus.CREATED);
		
	}
	
	@GetMapping("/sales/{soId}/items")
	public List<SalesItemDto> getAllOrderItmes(@PathVariable(value = "soId") String so_id){
		return ItemService.getAllItems(so_id);
	}
	
	@GetMapping("/sales/{soId}/items/{itemId}")
	public ResponseEntity<SalesItemDto> getItemDetails(
			@PathVariable(value = "soId") String so_id,
			@PathVariable(value = "itemId") long item_id){
		
		SalesItemDto salesItem = ItemService.getItem(so_id, item_id);
		
		return new ResponseEntity<>(salesItem,HttpStatus.OK);
	}
	
}
