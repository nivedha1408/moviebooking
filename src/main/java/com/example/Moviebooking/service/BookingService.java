package com.example.Moviebooking.service;

import com.example.Moviebooking.model.Booking;
import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.model.User;
import com.example.Moviebooking.repository.BookingRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {

        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Show show, User user, List<Seat> seats) {
        Booking booking = new Booking();
        booking.setShow(show);
        booking.setUser(user);
        booking.setSeats(seats); // Assuming one seat per booking for simplicity; extend for multiple
        booking.setStatus("PAYMENT_PENDING");
        booking.setBookingTime(LocalDateTime.now());
        return bookingRepository.save(booking);
    }





    public Booking getBookingById(Long id) {

        return bookingRepository.findById(id).orElse(null);
    }

    public void updateBookingStatus(Booking booking, String status) {
        booking.setStatus(status);
        bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(User user) {
        Page<Booking> bookingsPage =bookingRepository.findByUser_IdOrderByBookingTimeDesc(user.getId(), null);
        return bookingsPage.getContent();
    }
}

