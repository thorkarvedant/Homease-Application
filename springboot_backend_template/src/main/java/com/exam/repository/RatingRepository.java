package com.exam.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.entities.Rating;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    // ✅ vendor comes from booking.vendor.id
    List<Rating> findByBooking_Vendor_Id(Long vendorId);

    // ✅ customer comes from booking.customer.id
    List<Rating> findByBooking_Customer_Id(Long customerId);
    
    Optional<Rating> findByBooking_Id(Long bookingId);
}
