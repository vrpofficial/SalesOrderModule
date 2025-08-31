package com.vrp.official.api_microservice.entities;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
		name = "sales_orders", uniqueConstraints = {@UniqueConstraint(columnNames = {"so_id","lead_id"})}
)
public class sales_orders {
	
	@Id
	@Column(name = "so_id",length = 10)
	private String soId;
	
	@Column(name = "lead_id", nullable = false, length = 32)
	private String leadId;
	
	@Column(name = "emp_id", nullable = false, length = 10)
	private String empId;
	
	@Column(name = "cust_id", nullable = false, length = 32)
	private String custId;
	
	@Column(name = "product_price", nullable = false)
	private BigDecimal productPrice;
	
	@Column(name = "order_type", nullable = false, length = 5)
	private String orderType;
	
	@OneToMany(mappedBy = "SoObj", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<sales_item> itemObj = new HashSet<>();
}
