package com.exam.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exam.Enum.BookingStatus;
import com.exam.Enum.InvoiceStatus;
import com.exam.dtos.InvoiceRequestDTO;
import com.exam.dtos.InvoiceResponseDTO;
import com.exam.entities.Booking;
import com.exam.entities.Invoice;
import com.exam.repository.BookingRepository;
import com.exam.repository.InvoiceRepository;
import com.exam.service.InvoiceService;

@Service
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final BookingRepository bookingRepository;
    private final ModelMapper mapper;

    public InvoiceServiceImpl(
            InvoiceRepository invoiceRepository,
            BookingRepository bookingRepository,
            ModelMapper mapper) {
        this.invoiceRepository = invoiceRepository;
        this.bookingRepository = bookingRepository;
        this.mapper = mapper;
    }

    @Override
    public InvoiceResponseDTO generateInvoice(InvoiceRequestDTO dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new RuntimeException("Invoice can be generated only after service completion");
        }

        // ✅ Prevent duplicate invoice
        invoiceRepository.findByBooking_Id(booking.getId())
                .ifPresent(i -> {
                    throw new RuntimeException("Invoice already generated for this booking");
                });

        Invoice invoice = Invoice.builder()
                .invoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8))
                .booking(booking)
                .amount(booking.getTotalAmount())
                .status(InvoiceStatus.UNPAID)
                .build();

        return toResponse(invoiceRepository.save(invoice));
    }

    @Override
    public InvoiceResponseDTO getInvoiceById(Long id) {
        return toResponse(
                invoiceRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Invoice not found"))
        );
    }

    @Override
    public InvoiceResponseDTO getInvoiceByBooking(Long bookingId) {
        return toResponse(
                invoiceRepository.findByBooking_Id(bookingId)
                        .orElseThrow(() -> new RuntimeException("Invoice not found for booking"))
        );
    }

    @Override
    public List<InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public InvoiceResponseDTO updateInvoiceStatus(Long id, InvoiceStatus status) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        invoice.setStatus(status);
        return toResponse(invoiceRepository.save(invoice));
    }

    /* ✅ FINAL FIXED MAPPER */
    private InvoiceResponseDTO toResponse(Invoice invoice) {

        Booking booking = invoice.getBooking();

        // ✅ rate per hour from vendor
        BigDecimal ratePerHour =
                booking.getVendor().getService_price();

        // ✅ calculate hours from booking time
        long seconds = java.time.Duration.between(
                booking.getAcceptedAt(),
                booking.getCompletedAt()
        ).getSeconds();

        if (seconds < 1800) {
            seconds = 1800;
        }

        BigDecimal hours = BigDecimal.valueOf(seconds)
                .divide(BigDecimal.valueOf(3600), 2, java.math.RoundingMode.HALF_UP);

        return InvoiceResponseDTO.builder()
                .id(invoice.getId())
                .invoiceNumber(invoice.getInvoiceNumber())
                .bookingId(booking.getId())

                // ✅ NEW VALUES SENT TO FRONTEND
                .ratePerHour(ratePerHour)
                .hours(hours)

                .amount(invoice.getAmount())
                .status(invoice.getStatus())
                .createdAt(invoice.getCreatedAt())

                .customerName(
                        booking.getCustomer()
                               .getUser()
                               .getFullName()
                )
                .vendorName(
                        booking.getVendor()
                               .getUser()
                               .getFullName()
                )
                .serviceType(booking.getVendor().getServiceType().name())
                .build();
    }

}
