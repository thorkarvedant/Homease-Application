package com.exam.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exam.Enum.PaymentStatus;
import com.exam.dtos.PaymentRequestDTO;
import com.exam.dtos.PaymentResponseDTO;
import com.exam.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
//@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Create Payment
    @PostMapping
    public ResponseEntity<PaymentResponseDTO> createPayment(
            @Valid @RequestBody PaymentRequestDTO dto) {
        return new ResponseEntity<>(
                paymentService.createPayment(dto),
                HttpStatus.CREATED
        );
    }

    // Get Payment by ID
    @GetMapping(value="/{id}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                paymentService.getPaymentById(id)
        );
    }

    // Get All Payments
    @GetMapping
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments() {
        return ResponseEntity.ok(
                paymentService.getAllPayments()
        );
    }

    // Get Payments by Booking
    @GetMapping(value="/booking/{bookingId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByBooking(
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(
                paymentService.getPaymentsByBooking(bookingId)
        );
    }

    // Update Payment Status
    @PatchMapping(value="/{id}/status")
    public ResponseEntity<PaymentResponseDTO> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {
        return ResponseEntity.ok(
                paymentService.updatePaymentStatus(id, status)
        );
    }
}
