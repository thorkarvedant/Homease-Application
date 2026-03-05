package com.exam.dtos;

import java.time.LocalDateTime;

import com.exam.Enum.BookingStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponseDTO {

    private Long id;

    private Long customerId;
    private Long vendorId;
    private String serviceType;

    private String customerName;
    private String customer_phone;
    private String customer_address;
    private String customer_area;

    // ✅ ADD THESE TWO (THIS IS THE FIX)
    private String vendor_name;
    private String vendor_phone;

    private BookingStatus request_status;
    private LocalDateTime acceptedAt;
    private LocalDateTime completedAt;
}
