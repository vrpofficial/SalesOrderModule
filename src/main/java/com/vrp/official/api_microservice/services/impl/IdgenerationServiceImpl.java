package com.vrp.official.api_microservice.services.impl;

import org.springframework.stereotype.Service;

import com.vrp.official.api_microservice.entities.entity_idgeneration;
import com.vrp.official.api_microservice.exception.ResourceNotFoundException;
import com.vrp.official.api_microservice.repository.IdgenerationRepository;
import com.vrp.official.api_microservice.repository.SalesOrdersRepository;
import com.vrp.official.api_microservice.services.IdgenerationService;

@Service
public class IdgenerationServiceImpl implements IdgenerationService{
	
	private IdgenerationRepository Id_Repo;
	
	public IdgenerationServiceImpl(IdgenerationRepository IdRepository) {
		this.Id_Repo = IdRepository;
	}
	
	@Override
	public String getRecordById(String id) {
		
		entity_idgeneration id_entry = Id_Repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("entity_idgeneration", "id", id));
		String so_id = id_entry.getPrefix_name() + id_entry.getCurrent_value();
		
		id_entry.setCurrent_value(id_entry.getCurrent_value() + 1);
		Id_Repo.save(id_entry);
		
		return so_id;
		
	}

}
