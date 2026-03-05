package com.exam.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exam.Enum.PaymentStatus;
import com.exam.dtos.PaymentRequestDTO;
import com.exam.dtos.PaymentResponseDTO;
import com.exam.entities.Booking;
import com.exam.entities.Payment;
import com.exam.repository.BookingRepository;
import com.exam.repository.PaymentRepository;
import com.exam.service.PaymentService;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final ModelMapper mapper;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              BookingRepository bookingRepository,
                              ModelMapper mapper) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.mapper = mapper;
    }

    @Override
    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with id: " + dto.getBookingId()));

        Payment payment = Payment.builder()
                .booking(booking)
                .amount(dto.getAmount())
                .method(dto.getMethod())
                .transactionId(dto.getTransactionId())
                .status(PaymentStatus.PENDING)
                .build();

        Payment saved = paymentRepository.save(payment);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponseDTO getPaymentById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found with id: " + id));

        return toResponse(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponseDTO> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponseDTO> getPaymentsByBooking(Long bookingId) {

        return paymentRepository.findByBooking_Id(bookingId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public PaymentResponseDTO updatePaymentStatus(Long id, PaymentStatus status) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found with id: " + id));

        payment.setStatus(status);

        Payment saved = paymentRepository.save(payment);
        return toResponse(saved);
    }

    // 🔁 helper mapper
    private PaymentResponseDTO toResponse(Payment payment) {

        PaymentResponseDTO dto = mapper.map(payment, PaymentResponseDTO.class);
        dto.setBookingId(payment.getBooking().getId());
        return dto;
    }
}
