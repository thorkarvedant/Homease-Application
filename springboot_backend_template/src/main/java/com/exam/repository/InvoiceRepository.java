package com.exam.repository;

import com.exam.entities.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    // Find invoice by invoice number
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    // ✅ IMPORTANT: prevent duplicate invoice per booking
    Optional<Invoice> findByBooking_Id(Long bookingId);
}
