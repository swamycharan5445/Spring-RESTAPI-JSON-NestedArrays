package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.DeliveryAddress;

public interface DeliveryAddressRepo extends JpaRepository<DeliveryAddress, Integer>
{

}
