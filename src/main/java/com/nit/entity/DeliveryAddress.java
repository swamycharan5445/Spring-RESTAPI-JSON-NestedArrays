package com.nit.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAddress 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer did; 
	private String streetName;
	private String buildingName;
	private String flatNumber;
	private String city;
	private String state;
	private Integer pincode;
	
	@ManyToOne
    @JoinColumn(name = "user_id") // foreign key to ApplicationUserData
    private ApplicationUserData applicationUserData;

}
