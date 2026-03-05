package com.exam.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.exam.Enum.BookingStatus;
import com.exam.dtos.BookingRequestDTO;
import com.exam.dtos.BookingResponseDTO;
import com.exam.entities.Booking;
import com.exam.entities.Customer;
import com.exam.entities.Rating;
import com.exam.entities.Vendor;
import com.exam.repository.BookingRepository;
import com.exam.repository.CustomerRepository;
import com.exam.repository.RatingRepository;
import com.exam.repository.VendorRepository;
import com.exam.service.BookingService;


@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final VendorRepository vendorRepository;
    private final ModelMapper mapper;
    private final RatingRepository ratingRepository;


    public BookingServiceImpl(
            BookingRepository bookingRepository,
            CustomerRepository customerRepository,
            VendorRepository vendorRepository,
            RatingRepository ratingRepository,   // ✅ ADD
            ModelMapper mapper
    ) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.vendorRepository = vendorRepository;
        this.ratingRepository = ratingRepository; // ✅ ADD
        this.mapper = mapper;
    }
    

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with id: " + dto.getCustomerId()));

        Vendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() ->
                        new RuntimeException("Vendor not found with id: " + dto.getVendorId()));

        if (Boolean.FALSE.equals(vendor.getIsAvailable())) {
            throw new RuntimeException("Vendor is currently not available");
        }

        if (vendor.getUser() != null && Boolean.FALSE.equals(vendor.getUser().getIsActive())) {
            throw new RuntimeException("Vendor account is inactive");
        }

        Booking booking = Booking.builder()
                .customer(customer)
                .vendor(vendor)
                .status(BookingStatus.PENDING)
                .build();

        // ✅ only booked vendor becomes busy
        vendor.setIsAvailable(true);
        vendorRepository.save(vendor);

        Booking saved = bookingRepository.save(booking);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        return toResponse(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getBookingsByVendor(Long vendorId) {
        return bookingRepository.findByVendor_Id(vendorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findByCustomer_Id(customerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public BookingResponseDTO updateBookingStatus(Long bookingId, BookingStatus status) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        Vendor vendor = booking.getVendor();
        LocalDateTime now = LocalDateTime.now();

        booking.setStatus(status);

        if (status == BookingStatus.ACCEPTED) {
            booking.setAcceptedAt(now);
            vendor.setIsAvailable(false);
        }

        if (status == BookingStatus.COMPLETED) {

            if (booking.getAcceptedAt() == null) {
                booking.setAcceptedAt(now.minusMinutes(30));
            }

            booking.setCompletedAt(now);

            long seconds = Duration.between(
                    booking.getAcceptedAt(),
                    booking.getCompletedAt()
            ).getSeconds();

//            if (seconds < 1800) {
//                seconds = 0;
//            }

            booking.setTotalAmount(
                    vendor.getService_price()
                            .multiply(BigDecimal.valueOf(seconds))
                            .divide(BigDecimal.valueOf(3600), 2, RoundingMode.HALF_UP)
            );

            // ✅ vendor free again
            vendor.setIsAvailable(true);
            vendorRepository.save(vendor);
        }

        Booking saved = bookingRepository.save(booking);
        return toResponse(saved);
    }

    // ✅ FIXED: Upcoming Services API
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getUpcomingBookings(Long customerId) {
        return bookingRepository
                .findByCustomer_IdAndStatusIn(
                        customerId,
                        List.of(BookingStatus.PENDING, BookingStatus.ACCEPTED)
                )
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private BookingResponseDTO toResponse(Booking booking) {

        BookingResponseDTO res = new BookingResponseDTO();

        res.setId(booking.getId());
        res.setRequest_status(booking.getStatus());
        res.setAcceptedAt(booking.getAcceptedAt());
        res.setCompletedAt(booking.getCompletedAt());

        if (booking.getCustomer() != null) {
            res.setCustomerId(booking.getCustomer().getId());
            res.setCustomerName(
                    booking.getCustomer().getUser().getFullName()
            );
            res.setCustomer_phone(
                    booking.getCustomer().getUser().getPhone()
            );
            res.setCustomer_address(
                    booking.getCustomer().getUser().getAddress()
            );
            res.setCustomer_area(
                    booking.getCustomer().getArea().name()
            );
        }

        if (booking.getVendor() != null) {
            res.setVendorId(booking.getVendor().getId());

            res.setServiceType(
                    booking.getVendor().getServiceType().name()
            );

            // ✅ vendor name
            res.setVendor_name(
                    booking.getVendor().getUser().getFullName()
            );

            // ✅ vendor phone
            res.setVendor_phone(
                    booking.getVendor().getUser().getPhone()
            );
        }
        return res;
    }
    
    @Override
    public void addRating(Long bookingId, Integer ratingValue) {

        if (ratingValue < 1 || ratingValue > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new RuntimeException("Rating allowed only after service completion");
        }

        // ❌ Prevent re-rating
        ratingRepository.findByBooking_Id(bookingId)
                .ifPresent(r -> {
                	throw new ResponseStatusException(
                		    HttpStatus.CONFLICT, // 409
                		    "Rating already submitted"
                		);
                });

        // ✅ Save rating
        Rating rating = Rating.builder()
                .booking(booking)
                .ratingValue(ratingValue)
                .build();

        ratingRepository.save(rating);

        // 🔥 UPDATE VENDOR RATING STATS
        Vendor vendor = booking.getVendor();

        int oldCount = vendor.getRatingCount() == null ? 0 : vendor.getRatingCount();
        BigDecimal oldAvg = vendor.getRatingAvg() == null
                ? BigDecimal.ZERO
                : vendor.getRatingAvg();

        int newCount = oldCount + 1;

        BigDecimal newAvg = oldAvg
                .multiply(BigDecimal.valueOf(oldCount))
                .add(BigDecimal.valueOf(ratingValue))
                .divide(BigDecimal.valueOf(newCount), 2, RoundingMode.HALF_UP);

        vendor.setRatingCount(newCount);
        vendor.setRatingAvg(newAvg);

        vendorRepository.save(vendor);
    }

}
