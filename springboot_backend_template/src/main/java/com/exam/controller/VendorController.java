package com.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exam.Enum.ServiceType;
import com.exam.dtos.LoginRequestDTO;
import com.exam.dtos.VendorCreateRequestDTO;
import com.exam.dtos.VendorResponseDTO;
import com.exam.service.VendorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vendors")
@CrossOrigin(origins = "http://localhost:5173")
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @PostMapping(value="/register")
    public ResponseEntity<String> createVendor(
            @Valid @RequestBody VendorCreateRequestDTO dto) {

    	System.out.println("CUSTOMER REGISTER DTO = " + dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body( vendorService.createVendor(dto));
    }


    // Get Vendor by ID
    @GetMapping(value="/{id}")
    public ResponseEntity<VendorResponseDTO> getVendorById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                vendorService.getVendorById(id)
        );
    }

    // Get All Vendors
    @GetMapping
    public ResponseEntity<List<VendorResponseDTO>> getAllVendors() {
        return ResponseEntity.ok(
                vendorService.getAllVendors()
        );
    }

    // Update Availability
    @PatchMapping(value="/{id}/availability")
    public ResponseEntity<VendorResponseDTO> updateAvailability(
            @PathVariable Long id,
            @RequestParam Boolean available) {
        return ResponseEntity.ok(
                vendorService.updateAvailability(id, available)
        );
    }

    // Get Vendors by Service Type
    @GetMapping("/service-type/{serviceType}")
    
    public ResponseEntity<List<VendorResponseDTO>> getByServiceType(
            @PathVariable ServiceType serviceType) {
        return ResponseEntity.ok(
                vendorService.getVendorsByServiceType(serviceType)
        );
    }
    
    @PostMapping(value="/login")
    public ResponseEntity<VendorResponseDTO> login(
            @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(
                vendorService.login(dto.getEmail(), dto.getPassword())
        );
    }
    
    @PutMapping(value="/{vendorId}")
    public ResponseEntity<VendorResponseDTO> updateVendor(
            @PathVariable Long vendorId,
            @Valid @RequestBody VendorCreateRequestDTO dto) {
    	System.out.println("hi i am here");
        return ResponseEntity.ok(
                vendorService.updateVendor(vendorId, dto)
        );
    }
    
 // ADD THIS METHOD INSIDE VendorController (FINAL)

    @DeleteMapping(value="/{vendorId}")
    public ResponseEntity<String> deleteVendor(@PathVariable Long vendorId) {

        vendorService.deleteVendor(vendorId);

        return ResponseEntity.ok("Vendor deleted successfully");
    }

}
