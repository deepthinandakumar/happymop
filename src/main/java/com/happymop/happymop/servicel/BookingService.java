package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.Booking;
import com.happymop.happymop.entity.Provider;
import com.happymop.happymop.entity.ServiceEntity;
import com.happymop.happymop.entity.User;
import com.happymop.happymop.repository.BookingRepository;
import com.happymop.happymop.repository.ProviderRepository;
import com.happymop.happymop.repository.ServiceEntityRepository;
import com.happymop.happymop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final ProviderRepository providerRepo;
    private final ServiceEntityRepository serviceRepo;

    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }

    public Booking createBooking(Long userId, Long providerId, Long serviceId, Booking booking) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        Provider provider = providerRepo.findById(providerId)
                .orElseThrow(() -> new RuntimeException("Provider not found: " + providerId));
        ServiceEntity service = serviceRepo.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Service not found: " + serviceId));

        booking.setUser(user);
        booking.setProvider(provider);
        booking.setService(service);
        booking.setBookingDatetime(LocalDateTime.now());
        booking.setStatus("Pending");

        return bookingRepo.save(booking);
    }

    public Booking updateBookingStatus(Long id, String status) {
        Booking booking = getBookingById(id);
        booking.setStatus(status);
        return bookingRepo.save(booking);
    }

    public void deleteBooking(Long id) {
        if (!bookingRepo.existsById(id)) {
            throw new RuntimeException("Booking not found with id: " + id);
        }
        bookingRepo.deleteById(id);
    }
}
