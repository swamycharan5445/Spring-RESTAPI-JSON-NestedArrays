package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.ProductInformation;

public interface ProductInformationRepo extends JpaRepository<ProductInformation, Integer>
{

}
