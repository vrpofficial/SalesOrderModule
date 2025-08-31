package com.vrp.official.api_microservice.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.vrp.official.api_microservice.entities.sales_item;
import com.vrp.official.api_microservice.entities.sales_orders;
import com.vrp.official.api_microservice.exception.DataMisMatchException;
import com.vrp.official.api_microservice.exception.ResourceNotFoundException;
import com.vrp.official.api_microservice.payload.SalesItemDto;
import com.vrp.official.api_microservice.payload.SalesItemResponse;
import com.vrp.official.api_microservice.payload.SalesOrderDto;
import com.vrp.official.api_microservice.payload.SalesOrderResponse;
import com.vrp.official.api_microservice.repository.SalesItemRespository;
import com.vrp.official.api_microservice.repository.SalesOrdersRepository;
import com.vrp.official.api_microservice.services.SalesItemService;

@Service
public class SalesItemServiceImpl implements SalesItemService {
	
	private SalesItemRespository itemRepo;
	private SalesOrdersRepository SoRepo;
	
	private ModelMapper entityMapper;
	
	public SalesItemServiceImpl(SalesItemRespository itemRepo,SalesOrdersRepository SoRepo,ModelMapper entityMapper) {
		this.itemRepo = itemRepo;
		this.SoRepo = SoRepo;
		this.entityMapper = entityMapper;
	}
	
	@Override
	public SalesItemDto createItem(String so_id, SalesItemDto itemData) {
		
		sales_item item_data = convertDTOToItemObj(itemData);
		
		sales_orders so_data = SoRepo.findById(so_id).orElseThrow(() -> new ResourceNotFoundException("sales_orders","so_id",so_id));
		
		item_data.setSoObj(so_data);
		
		sales_item return_data = itemRepo.save(item_data);
		
		return convertToDTO(return_data);
	}
	
	@Override
	public List<SalesItemDto> getAllItems(String so_id) {

		
		List<sales_item> ItemDetails = itemRepo.findBySoId(so_id);
		
		List<SalesItemDto> data = ItemDetails.stream().map( items -> convertToDTO(items)).collect(Collectors.toList());
		
		return data;
	
	}
	
	private sales_item convertDTOToItemObj(SalesItemDto salesItemDto) {
//		sales_item item_obj = new sales_item();
//		item_obj.setId(salesItemDto.getId());
//		item_obj.setProduct_id(salesItemDto.getProduct_id());
//		item_obj.setProduct_no(salesItemDto.getProduct_no());
//		item_obj.setQuantity(salesItemDto.getQuantity());
		sales_item item_obj = entityMapper.map(salesItemDto, sales_item.class);
		return item_obj;
	}

	private SalesItemDto convertToDTO(sales_item itemObj) {
//		SalesItemDto ItemResponse = new SalesItemDto();
//		ItemResponse.setId(itemObj.getId());
//		ItemResponse.setProduct_id(itemObj.getProduct_id());
//		ItemResponse.setProduct_no(itemObj.getProduct_no());
//		ItemResponse.setQuantity(itemObj.getQuantity());
		SalesItemDto ItemResponse = entityMapper.map(itemObj, SalesItemDto.class);
		return ItemResponse;
	}

	@Override
	public SalesItemDto getItem(String so_id, long item_id) {
		
		sales_orders so_data = SoRepo.findById(so_id).orElseThrow(() -> new ResourceNotFoundException("sales_orders","so_id",so_id));
		sales_item item_data = itemRepo.findById(item_id).orElseThrow(() -> new ResourceNotFoundException("sales_item","id",Long.toString(item_id)));
		
		if(!item_data.getSoObj().getSoId().equals(so_id)) {
			throw new DataMisMatchException(HttpStatus.BAD_REQUEST,item_id + " not belongs to the " + so_id);
		}
		
		return convertToDTO(item_data);
	}
}
