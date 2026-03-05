package com.exam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.Enum.PaymentStatus;
import com.exam.entities.Booking;
import com.exam.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByBooking(Booking booking);
    List<Payment> findByBooking_Id(Long bookingId);

    // optional (reports / admin)
    List<Payment> findByStatus(PaymentStatus status);
}
