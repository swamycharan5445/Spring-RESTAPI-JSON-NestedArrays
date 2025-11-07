package com.nit.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.dto.ApplicationUserDataRequest;
import com.nit.dto.DeliveryAddressRequest;
import com.nit.dto.ProductInformationRequest;
import com.nit.entity.ApplicationUserData;
import com.nit.entity.DeliveryAddress;
import com.nit.entity.ProductInformation;
import com.nit.repository.ApplicationUserDataRepo;

@Service
public class ApplicaionService {

    @Autowired
    private ApplicationUserDataRepo applicationUserDataRepo;

    public String insertToDb(ApplicationUserDataRequest request) {
        // 1. Create main user object
        ApplicationUserData user = new ApplicationUserData();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());
        user.setPaymentStatus(request.getPaymentStatus());

        // 2. Convert and map delivery addresses
        List<DeliveryAddress> addressList = new ArrayList<>();
        for (DeliveryAddressRequest addressRequest : request.getDeliveryAddresses()) {
            DeliveryAddress address = new DeliveryAddress();
            address.setStreetName(addressRequest.getStreetName());
            address.setBuildingName(addressRequest.getBuildingName());
            address.setFlatNumber(addressRequest.getFlatNumber());
            address.setCity(addressRequest.getCity());
            address.setState(addressRequest.getState());
            address.setPincode(addressRequest.getPincode());

            // Set back-reference to user
            address.setApplicationUserData(user);
            addressList.add(address);
        }

        // Set the list of addresses to user
        user.setDeliveryAddresses(addressList);

        // 3. Convert and map product information
        List<ProductInformation> productList = new ArrayList<>();
        for (ProductInformationRequest productRequest : request.getProductInformations()) {
            ProductInformation product = new ProductInformation();
            product.setProductName(productRequest.getProductName());
            product.setPrice(productRequest.getPrice());
            product.setQuantity(productRequest.getQuantity());

            // Set back-reference to user
            product.setApplicationUserData(user);
            productList.add(product);
        }

        // Set the list of products to user
        user.setProductInformations(productList);
        
        user.setPaymentStatus(request.getPaymentStatus());
        
        // 4. Save everything in one go (because of Cascade.ALL)
        applicationUserDataRepo.save(user);

        return " User and related data saved successfully!";
    }
}
