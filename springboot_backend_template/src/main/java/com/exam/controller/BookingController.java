package com.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exam.Enum.BookingStatus;
import com.exam.dtos.BookingRequestDTO;
import com.exam.dtos.BookingResponseDTO;
import com.exam.entities.Customer;
import com.exam.repository.CustomerRepository;
import com.exam.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final CustomerRepository customerRepository;

    public BookingController(
            BookingService bookingService,
            CustomerRepository customerRepository
    ) {
        this.bookingService = bookingService;
        this.customerRepository = customerRepository;
    }

    /* ================= CREATE BOOKING ================= */
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(
            @Valid @RequestBody BookingRequestDTO dto) {

        return new ResponseEntity<>(
                bookingService.createBooking(dto),
                HttpStatus.CREATED
        );
    }

    /* ================= GET BOOKING BY ID ================= */
    @GetMapping(value="/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.getBookingById(id)
        );
    }

    /* ================= GET ALL BOOKINGS (ADMIN) ================= */
    @GetMapping(consumes = "application/json",
    	    produces = "application/json")
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings()
        );
    }

    /* ================= GET BOOKINGS BY VENDOR (ALL STATUS) ================= */
    @GetMapping(value="/vendor/{vendorId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByVendor(
            @PathVariable Long vendorId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByVendor(vendorId)
        );
    }

    /* ================= GET BOOKINGS BY CUSTOMER ID (ALL STATUS) ================= */
    @GetMapping(value="/customer/{customerId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByCustomer(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByCustomer(customerId)
        );
    }

    /* ================= GET BOOKINGS BY USER ID (FIX FOR FRONTEND) ================= */
    @GetMapping(value="/customer/by-user/{userId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByUserId(
            @PathVariable Long userId) {

        Customer customer = customerRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found for userId: " + userId));

        return ResponseEntity.ok(
                bookingService.getBookingsByCustomer(customer.getId())
        );
    }

    /* ================= GET UPCOMING BOOKINGS (PENDING + ACCEPTED) ================= */
    @GetMapping(value="/upcoming/{customerId}")
    public ResponseEntity<List<BookingResponseDTO>> getUpcomingBookings(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                bookingService.getUpcomingBookings(customerId)
        );
    }

    /* ================= UPDATE BOOKING STATUS ================= */
    @PatchMapping(value="/{bookingId}/status")
    public ResponseEntity<BookingResponseDTO> updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam String status) {

        BookingStatus bookingStatus =
                BookingStatus.valueOf(status.toUpperCase());

        return ResponseEntity.ok(
                bookingService.updateBookingStatus(bookingId, bookingStatus)
        );
    }
    
    @PostMapping(value="/{bookingId}/rating")
    public ResponseEntity<Void> addRating(
            @PathVariable Long bookingId,
            @RequestParam Integer rating) {

        bookingService.addRating(bookingId, rating);
        return ResponseEntity.ok().build();
    }

}
