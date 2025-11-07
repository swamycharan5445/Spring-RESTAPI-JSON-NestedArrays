package com.nit.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class ApplicationUserData 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer uid;
	private String name;
	private String email;
	private String mobileNumber;
	
//  One-to-many with DeliveryAddress
	
    @OneToMany(mappedBy = "applicationUserData", cascade = CascadeType.ALL)
	private List<ProductInformation> productInformations; 
    
	
//  One-to-many with ProductInformation
    
    @OneToMany(mappedBy = "applicationUserData", cascade = CascadeType.ALL)
	private List<DeliveryAddress> deliveryAddresses;
	
    
	private String paymentStatus;

}
