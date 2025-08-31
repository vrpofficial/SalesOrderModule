package com.vrp.official.api_microservice.services.impl;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.aspectj.weaver.ast.Or;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.vrp.official.api_microservice.entities.entity_idgeneration;
import com.vrp.official.api_microservice.entities.sales_orders;
import com.vrp.official.api_microservice.exception.ResourceNotFoundException;
import com.vrp.official.api_microservice.payload.SalesOrderDto;
import com.vrp.official.api_microservice.payload.SalesOrderResponse;
import com.vrp.official.api_microservice.repository.IdgenerationRepository;
import com.vrp.official.api_microservice.repository.SalesOrdersRepository;
import com.vrp.official.api_microservice.services.IdgenerationService;
import com.vrp.official.api_microservice.services.SalesOrderService;

@Service
public class SalesOrderServiceImpl implements SalesOrderService{
	
	private SalesOrdersRepository SoRepository; 
	
	@Autowired private IdgenerationService idService;
	//@Autowired private ModelMapper entityMapper;
	
	public SalesOrderServiceImpl(SalesOrdersRepository soRepository) {
		this.SoRepository = soRepository;
	}

	@Override
	public SalesOrderDto createOrder(SalesOrderDto salesOrderDto) {
		
		String SO_ID = getGeneratedSOID();
		
		salesOrderDto.setSo_id(SO_ID);
		sales_orders so_data = convertDTOToSoObj(salesOrderDto);
		
		return convertToDTO(SoRepository.save(so_data));
	}
	
	@Override
	public SalesOrderResponse getAllOrders(int pageNo, int pageSize, String sortBy, String sortType) {
		
		Sort sort = sortType.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		
		Pageable page = PageRequest.of(pageNo, pageSize, sort);
		
		Page<sales_orders> orderDetails = SoRepository.findAll(page);
		
		List<sales_orders> listOfOrders = orderDetails.getContent();
		
		List<SalesOrderDto> data = listOfOrders.stream().map( order -> convertToDTO(order)).collect(Collectors.toList());
		
		SalesOrderResponse response = new SalesOrderResponse();
		response.setPageNo(orderDetails.getNumber());
		response.setPageSize(orderDetails.getSize());
		response.setTotalPages(orderDetails.getTotalPages());
		response.setTotalRecords(orderDetails.getTotalElements());
		response.setLast(orderDetails.isLast());
		response.setData(data);
		
		return response;
	}
	
	private String getGeneratedSOID() {
		
		String so_id = idService.getRecordById("so_id");
		return so_id;
	}

	private sales_orders convertDTOToSoObj(SalesOrderDto salesOrderDto) {
		sales_orders so_obj = new sales_orders();
		so_obj.setSoId(salesOrderDto.getSo_id());
		so_obj.setLeadId(salesOrderDto.getLead_id());
		so_obj.setEmpId(salesOrderDto.getEmp_id());
		so_obj.setCustId(salesOrderDto.getCust_id());
		so_obj.setOrderType(salesOrderDto.getOrder_type());
		so_obj.setProductPrice(salesOrderDto.getProduct_price());
		//sales_orders so_obj = entityMapper.map(salesOrderDto, sales_orders.class);
		return so_obj;
	}

	private SalesOrderDto convertToDTO(sales_orders SOObj) {
		SalesOrderDto OrderResponse = new SalesOrderDto();
		OrderResponse.setCust_id(SOObj.getCustId());
		OrderResponse.setEmp_id(SOObj.getEmpId());
		OrderResponse.setLead_id(SOObj.getLeadId());
		OrderResponse.setSo_id(SOObj.getSoId());
		OrderResponse.setOrder_type(SOObj.getOrderType());
		OrderResponse.setProduct_price(SOObj.getProductPrice());
		//SalesOrderDto OrderResponse = entityMapper.map(SOObj, SalesOrderDto.class);
		return OrderResponse;
	}

}
