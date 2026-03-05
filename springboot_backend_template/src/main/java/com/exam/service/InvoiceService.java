package com.exam.service;

import java.util.List;

import com.exam.Enum.InvoiceStatus;
import com.exam.dtos.InvoiceRequestDTO;
import com.exam.dtos.InvoiceResponseDTO;

public interface InvoiceService {

    InvoiceResponseDTO generateInvoice(InvoiceRequestDTO dto);

    InvoiceResponseDTO getInvoiceById(Long id);

    InvoiceResponseDTO getInvoiceByBooking(Long bookingId);

    List<InvoiceResponseDTO> getAllInvoices();

    InvoiceResponseDTO updateInvoiceStatus(Long id, InvoiceStatus status);
}
