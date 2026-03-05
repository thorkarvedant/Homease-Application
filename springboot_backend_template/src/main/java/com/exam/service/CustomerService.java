package com.exam.service;

import com.exam.dtos.CustomerCreateRequestDTO;
import com.exam.dtos.CustomerResponseDTO;

public interface CustomerService {
    CustomerResponseDTO createCustomer(CustomerCreateRequestDTO dto);
    CustomerResponseDTO login(String email, String password);
    CustomerResponseDTO updateCustomer(Long customerId, CustomerCreateRequestDTO dto);
    void deleteCustomer(Long customerId);


}
