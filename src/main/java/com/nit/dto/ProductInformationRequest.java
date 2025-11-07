package com.nit.dto;

import lombok.Data;

@Data
public class ProductInformationRequest 
{
	private Integer productId;
	private String productName;
	private Double price;
	private Integer quantity;
	
}
