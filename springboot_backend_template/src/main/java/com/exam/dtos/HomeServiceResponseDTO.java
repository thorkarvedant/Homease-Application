package com.exam.dtos;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HomeServiceResponseDTO {

    private Long id;

    // for service category display (frontend icons & labels)
    private String key;       // ELECTRICIAN, PLUMBER
    private String label;     // Electrician, Plumber

    // service details
    private String description;
    private BigDecimal price;

    // vendor info (optional, used in service listing)
    private Long vendorId;
    private String vendorName;
}
