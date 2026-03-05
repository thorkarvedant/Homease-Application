package com.exam.dtos;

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
public class CustomerResponseDTO {

    private Long id;        // customer id
    private Long userId;

    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String area;
    private Boolean isActive;
    
    private String token;
    private String role;
}
