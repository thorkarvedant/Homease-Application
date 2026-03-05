package com.exam.dtos;

import java.math.BigDecimal;

import com.exam.Enum.ServiceType;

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
public class VendorResponseDTO {

    // identifiers
    private Long vendorId;
    private Long userId;

    // personal info
    private String fullName;
    private String email;
    private String phone;
    private String shop_address;
    private String area;
   

    // service info
    private ServiceType serviceType;   // PLUMBER, ELECTRICIAN, etc.
    private Boolean isAvailable;

    // rating info
    private BigDecimal ratingAvg;
    private Integer ratingCount;
    
    @Builder.Default
    private Boolean isActive=true;    // account status
    
    private BigDecimal service_price;
    private String token;
    private String role;
}
