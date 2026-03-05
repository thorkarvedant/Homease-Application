package com.exam.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.dtos.CustomerCreateRequestDTO;
import com.exam.dtos.CustomerResponseDTO;
import com.exam.dtos.LoginRequestDTO;
import com.exam.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
//@CrossOrigin(origins = "http://localhost:5173")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(value="/register")
    public ResponseEntity<CustomerResponseDTO> create(@Valid @RequestBody CustomerCreateRequestDTO dto) {
    	
    	System.out.println("CUSTOMER REGISTER DTO = " + dto);
        return new ResponseEntity<>(
                customerService.createCustomer(dto),
                HttpStatus.CREATED
        );
    }
    
    @PostMapping(value="/login")
    public ResponseEntity<CustomerResponseDTO> login(
            @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(
                customerService.login(dto.getEmail(), dto.getPassword())
        );
    }
    
 // ✅ UPDATE CUSTOMER INFO (BY DTO)
    @PutMapping(value="/{customerId}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerCreateRequestDTO dto) {

        return ResponseEntity.ok(
                customerService.updateCustomer(customerId, dto)
        );
    }
    
 // ADD THIS METHOD INSIDE CustomerController (FINAL)

    @DeleteMapping(value="/{customerId}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long customerId) {

        customerService.deleteCustomer(customerId);

        return ResponseEntity.ok("Customer deleted successfully");
    }

}
