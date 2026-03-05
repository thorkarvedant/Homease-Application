package com.exam.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.exam.Enum.InvoiceStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class InvoiceResponseDTO {

    private Long id;
    private String invoiceNumber;

    private String customerName;
    private String vendorName;

    private Long bookingId;

    // ✅ NEW FIELDS
    private BigDecimal ratePerHour;
    private BigDecimal hours;

    private BigDecimal amount;
    private String serviceType;

    private InvoiceStatus status;
    private LocalDateTime createdAt;
}
