package com.exam.dtos;

import java.time.LocalDateTime;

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
public class RatingResponseDTO {

    private Long id;

    private Long bookingId;

    private Long vendorId;
    private Long customerId;

    private Integer ratingValue;

    private LocalDateTime createdAt;
}
