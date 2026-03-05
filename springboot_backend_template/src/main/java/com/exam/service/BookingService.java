package com.exam.service;

import java.util.List;

import com.exam.Enum.BookingStatus;
import com.exam.dtos.BookingRequestDTO;
import com.exam.dtos.BookingResponseDTO;
import com.exam.entities.Booking;

public interface BookingService {

    BookingResponseDTO createBooking(BookingRequestDTO dto);

    BookingResponseDTO getBookingById(Long id);

    List<BookingResponseDTO> getAllBookings();

    List<BookingResponseDTO> getBookingsByVendor(Long vendorId);

    List<BookingResponseDTO> getBookingsByCustomer(Long customerId);

    BookingResponseDTO updateBookingStatus(Long bookingId, BookingStatus status);
    
    List<BookingResponseDTO> getUpcomingBookings(Long customerId);
    
    void addRating(Long bookingId, Integer ratingValue);

}
