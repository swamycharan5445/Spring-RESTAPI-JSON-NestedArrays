package com.nit.dto;

import java.util.List;

import lombok.Data;

@Data
public class ApplicationUserDataRequest 
{
	private String name;
	private String email;
	private String mobileNumber;
	private List<ProductInformationRequest> productInformations;
	private List<DeliveryAddressRequest> deliveryAddresses;
	private String paymentStatus;

}
