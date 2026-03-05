package com.exam.service;

import java.util.List;

import com.exam.Enum.ServiceType;
import com.exam.dtos.VendorCreateRequestDTO;
import com.exam.dtos.VendorResponseDTO;

public interface VendorService {

	 String createVendor(VendorCreateRequestDTO dto);

    VendorResponseDTO getVendorById(Long id);

    List<VendorResponseDTO> getAllVendors();

    VendorResponseDTO updateAvailability(Long vendorId, Boolean isAvailable);
    
    List<VendorResponseDTO> getVendorsByServiceType(ServiceType serviceType);
    
    VendorResponseDTO login(String email, String password);

    VendorResponseDTO updateVendor(Long vendorId, VendorCreateRequestDTO dto);
    
    void deleteVendor(Long vendorId);


}
