package com.exam.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exam.dtos.RatingRequestDTO;
import com.exam.dtos.RatingResponseDTO;
import com.exam.entities.Booking;
import com.exam.entities.Rating;
import com.exam.entities.Vendor;
import com.exam.repository.BookingRepository;
import com.exam.repository.RatingRepository;
import com.exam.repository.VendorRepository;
import com.exam.service.RatingService;

@Service
@Transactional
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;
    private final BookingRepository bookingRepository;
    private final VendorRepository vendorRepository;
    private final ModelMapper mapper;

    public RatingServiceImpl(
            RatingRepository ratingRepository,
            BookingRepository bookingRepository,
            VendorRepository vendorRepository,
            ModelMapper mapper) {

        this.ratingRepository = ratingRepository;
        this.bookingRepository = bookingRepository;
        this.vendorRepository = vendorRepository;
        this.mapper = mapper;
    }

    // ✅ Add Rating + Update Vendor Rating
    @Override
    public RatingResponseDTO addRating(RatingRequestDTO dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with id: " + dto.getBookingId()));

        // ❌ Prevent duplicate rating per booking
        ratingRepository.findByBooking_Id(dto.getBookingId())
                .ifPresent(r -> {
                    throw new RuntimeException("Rating already exists for this booking");
                });

        Rating rating = Rating.builder()
                .booking(booking)
                .ratingValue(dto.getRatingValue())
                .build();

        Rating savedRating = ratingRepository.save(rating);

        // 🔥 Update vendor rating safely
        Vendor vendor = booking.getVendor();

        int oldCount = vendor.getRatingCount() == null ? 0 : vendor.getRatingCount();
        BigDecimal oldAvg = vendor.getRatingAvg() == null
                ? BigDecimal.ZERO
                : vendor.getRatingAvg();

        int newCount = oldCount + 1;

        BigDecimal newAvg = oldAvg
                .multiply(BigDecimal.valueOf(oldCount))
                .add(BigDecimal.valueOf(dto.getRatingValue()))
                .divide(BigDecimal.valueOf(newCount), 2, RoundingMode.HALF_UP);

        vendor.setRatingCount(newCount);
        vendor.setRatingAvg(newAvg);

        vendorRepository.save(vendor);

        return toResponseDTO(savedRating);
    }

    @Override
    @Transactional(readOnly = true)
    public RatingResponseDTO getRatingById(Long id) {

        Rating rating = ratingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Rating not found with id: " + id));

        return toResponseDTO(rating);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RatingResponseDTO> getAllRatings() {

        return ratingRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RatingResponseDTO> getRatingsByVendor(Long vendorId) {

        return ratingRepository.findByBooking_Vendor_Id(vendorId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RatingResponseDTO> getRatingsByCustomer(Long customerId) {

        return ratingRepository.findByBooking_Customer_Id(customerId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // 🔁 Mapping helper
    private RatingResponseDTO toResponseDTO(Rating rating) {

        RatingResponseDTO res = mapper.map(rating, RatingResponseDTO.class);

        if (rating.getBooking() != null) {
            res.setBookingId(rating.getBooking().getId());

            if (rating.getBooking().getVendor() != null) {
                res.setVendorId(rating.getBooking().getVendor().getId());
            }

            if (rating.getBooking().getCustomer() != null) {
                res.setCustomerId(rating.getBooking().getCustomer().getId());
            }
        }
        return res;
    }
}
