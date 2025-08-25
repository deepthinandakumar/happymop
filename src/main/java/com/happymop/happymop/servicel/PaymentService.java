package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.Booking;
import com.happymop.happymop.entity.Payment;
import com.happymop.happymop.repository.BookingRepository;
import com.happymop.happymop.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final BookingRepository bookingRepo;

    public List<Payment> getAllPayments() {
        return paymentRepo.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
    }

    public Payment makePayment(Long bookingId, Payment payment) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        payment.setBooking(booking);
        payment.setPaidAt(LocalDateTime.now());
        payment.setStatus("Completes");
//        payment.setPaymentDate(LocalDateTime.now());
//        payment.setPaymentStatus("Completed"); // in real case, update after gateway response

        return paymentRepo.save(payment);
    }

    public void deletePayment(Long id) {
        if (!paymentRepo.existsById(id)) {
            throw new RuntimeException("Payment not found with id: " + id);
        }
        paymentRepo.deleteById(id);
    }
}
