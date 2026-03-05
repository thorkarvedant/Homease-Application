package com.exam.service;

import java.util.List;

import com.exam.Enum.PaymentStatus;
import com.exam.dtos.PaymentRequestDTO;
import com.exam.dtos.PaymentResponseDTO;

public interface PaymentService {

    PaymentResponseDTO createPayment(PaymentRequestDTO dto);

    PaymentResponseDTO getPaymentById(Long id);

    List<PaymentResponseDTO> getAllPayments();

    List<PaymentResponseDTO> getPaymentsByBooking(Long bookingId);

    PaymentResponseDTO updatePaymentStatus(Long id, PaymentStatus status);
}
