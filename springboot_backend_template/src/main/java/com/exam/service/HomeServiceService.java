package com.exam.service;

import java.util.List;

import com.exam.dtos.HomeServiceRequestDTO;
import com.exam.dtos.HomeServiceResponseDTO;

public interface HomeServiceService {

    HomeServiceResponseDTO createService(HomeServiceRequestDTO dto);

    HomeServiceResponseDTO getServiceById(Long id);

    List<HomeServiceResponseDTO> getAllServices();

    List<HomeServiceResponseDTO> getServicesByVendor(Long vendorId);

    HomeServiceResponseDTO updateService(Long id, HomeServiceRequestDTO dto);
}
