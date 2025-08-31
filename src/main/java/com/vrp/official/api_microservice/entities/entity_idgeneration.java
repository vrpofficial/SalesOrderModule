package com.vrp.official.api_microservice.entities;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(
		name = "entityid_data", uniqueConstraints = {@UniqueConstraint(columnNames = {"id"})}
)
/** Auto Custom id generation table **/
public class entity_idgeneration {
	
	@Id @Column(name = "id", nullable = false, length = 32)
	private String id;
	
	@Column(name = "prefix_name", nullable = false, length = 5)
	private String prefix_name;
	
	@Column(name = "entity_name", nullable = false, length = 32)
	private String entity_name;
	
	@Column(name = "min_value", nullable = false, length = 11)
	private Long min_value;
	
	@Column(name = "current_value", nullable = false, length = 11)
	private Long current_value;
	
	@Column(name = "max_value", nullable = false, length = 11)
	private Long max_value;
	
}
