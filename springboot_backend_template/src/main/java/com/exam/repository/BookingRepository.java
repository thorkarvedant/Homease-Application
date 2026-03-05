package com.exam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.Enum.BookingStatus;
import com.exam.entities.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByVendor_Id(Long vendorId);

    List<Booking> findByCustomer_Id(Long customerId);
    
    List<Booking> findByCustomer_IdAndStatusIn(Long customerId, List<BookingStatus> statuses);
}
