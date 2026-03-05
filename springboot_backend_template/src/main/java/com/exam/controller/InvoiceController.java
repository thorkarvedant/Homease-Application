package com.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exam.Enum.InvoiceStatus;
import com.exam.dtos.InvoiceRequestDTO;
import com.exam.dtos.InvoiceResponseDTO;
import com.exam.service.InvoiceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "http://localhost:5173") // ✅ REQUIRED
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    // Generate Invoice
    @PostMapping
    public ResponseEntity<InvoiceResponseDTO> generateInvoice(
            @Valid @RequestBody InvoiceRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(invoiceService.generateInvoice(dto));
    }

    // Get by ID
    @GetMapping(value="/{id}")
    public ResponseEntity<InvoiceResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(invoiceService.getInvoiceById(id));
    }

    // Get by Booking
    @GetMapping(value="/booking/{bookingId}")
    public ResponseEntity<InvoiceResponseDTO> getByBooking(@PathVariable Long bookingId) {
        return ResponseEntity.ok(invoiceService.getInvoiceByBooking(bookingId));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<InvoiceResponseDTO>> getAll() {
        return ResponseEntity.ok(invoiceService.getAllInvoices());
    }

    // Update status (PAID)
    @PatchMapping(value="/{id}/status")
    public ResponseEntity<InvoiceResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam InvoiceStatus status) {
        return ResponseEntity.ok(invoiceService.updateInvoiceStatus(id, status));
    }
}
