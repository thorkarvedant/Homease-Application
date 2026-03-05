package com.exam.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceRequestDTO {

    @NotNull(message = "Booking id is required")
    private Long bookingId;
}
