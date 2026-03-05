package com.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exam.dtos.RatingRequestDTO;
import com.exam.dtos.RatingResponseDTO;
import com.exam.service.RatingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ratings")
//@CrossOrigin(origins = "http://localhost:5173")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    // Add Rating
    @PostMapping
    public ResponseEntity<RatingResponseDTO> addRating(
            @Valid @RequestBody RatingRequestDTO dto) {
        return new ResponseEntity<>(
                ratingService.addRating(dto),
                HttpStatus.CREATED
        );
    }

    // Get Rating by ID
    @GetMapping(value="/{id}")
    public ResponseEntity<RatingResponseDTO> getRatingById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                ratingService.getRatingById(id)
        );
    }

    // Get All Ratings
    @GetMapping
    public ResponseEntity<List<RatingResponseDTO>> getAllRatings() {
        return ResponseEntity.ok(
                ratingService.getAllRatings()
        );
    }

    // Get Ratings by Vendor
    @GetMapping(value="/vendor/{vendorId}")
    public ResponseEntity<List<RatingResponseDTO>> getRatingsByVendor(
            @PathVariable Long vendorId) {
        return ResponseEntity.ok(
                ratingService.getRatingsByVendor(vendorId)
        );
    }

    // Get Ratings by Customer
    @GetMapping(value="/customer/{customerId}")
    public ResponseEntity<List<RatingResponseDTO>> getRatingsByCustomer(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(
                ratingService.getRatingsByCustomer(customerId)
        );
    }
}
