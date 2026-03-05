package com.exam.service;

import java.util.List;

import com.exam.dtos.RatingRequestDTO;
import com.exam.dtos.RatingResponseDTO;

public interface RatingService {

    RatingResponseDTO addRating(RatingRequestDTO dto);

    RatingResponseDTO getRatingById(Long id);

    List<RatingResponseDTO> getAllRatings();

    List<RatingResponseDTO> getRatingsByVendor(Long vendorId);

    List<RatingResponseDTO> getRatingsByCustomer(Long customerId);
}
