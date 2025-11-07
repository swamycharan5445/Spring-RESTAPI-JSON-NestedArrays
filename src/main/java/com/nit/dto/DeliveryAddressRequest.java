package com.nit.dto;

import lombok.Data;

@Data
public class DeliveryAddressRequest 
{
	private String streetName;
	private String buildingName;
	private String flatNumber;
	private String city;
	private String state;
	private Integer pincode;

}
