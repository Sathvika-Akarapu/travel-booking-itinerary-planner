package com.example.demo.Service;

import com.example.demo.Entity.Payment;

import java.util.List;

public interface PaymentService {

    List<Payment> getAllPayments();

    Payment getPaymentById(Long id);

    List<Payment> getPaymentsByBookingId(Long bookingId);

    Payment savePayment(Payment payment);

    Payment updatePayment(Long id, Payment payment);

    void deletePayment(Long id);
}
