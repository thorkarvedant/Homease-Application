package com.exam.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDTO {

    @NotNull(message = "Customer ID is required")
    private Long customerId; //we can take address from here also by Id

    @NotNull(message = "Vendor ID is required")
    private Long vendorId;

//    @NotNull(message = "Service ID is required")
//    private Long serviceId;

//    @NotBlank(message = "Area is required")
//    private Area area;

//    @NotNull(message = "Area ID is required")
//    private Long areaId;
}
