package com.example.Moviebooking.service;

import com.example.Moviebooking.model.Booking;
import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.model.User;
import com.example.Moviebooking.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private BookingService bookingService;

    private Show show;
    private User user;
    private Seat seat;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        show = new Show();
        show.setId(1L);

        user = new User();
        user.setId(10L);

        seat = new Seat();
        seat.setId(100L);
    }

    @Test
    void testCreateBooking() {
        Booking savedBooking = new Booking();
        savedBooking.setId(1L);

        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);

        Booking result = bookingService.createBooking(show, user, List.of(seat));

        ArgumentCaptor<Booking> captor = ArgumentCaptor.forClass(Booking.class);
        verify(bookingRepository).save(captor.capture());
        Booking captured = captor.getValue();

        assertEquals(show, captured.getShow());
        assertEquals(user, captured.getUser());
        assertEquals(1, captured.getSeats().size());
        assertEquals("PAYMENT_PENDING", captured.getStatus());
        assertNotNull(captured.getBookingTime());

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetBookingById_Found() {
        Booking booking = new Booking();
        booking.setId(2L);

        when(bookingRepository.findById(2L)).thenReturn(Optional.of(booking));

        Booking result = bookingService.getBookingById(2L);

        assertNotNull(result);
        assertEquals(2L, result.getId());
        verify(bookingRepository, times(1)).findById(2L);
    }

    @Test
    void testGetBookingById_NotFound() {
        when(bookingRepository.findById(99L)).thenReturn(Optional.empty());

        Booking result = bookingService.getBookingById(99L);

        assertNull(result);
        verify(bookingRepository, times(1)).findById(99L);
    }

    @Test
    void testUpdateBookingStatus() {
        Booking booking = new Booking();
        booking.setId(3L);
        booking.setStatus("PAYMENT_PENDING");

        bookingService.updateBookingStatus(booking, "CONFIRMED");

        assertEquals("CONFIRMED", booking.getStatus());
        verify(bookingRepository, times(1)).save(booking);
    }

    @Test
    void testGetBookingsByUser() {
        Booking booking = new Booking();
        booking.setId(4L);
        booking.setBookingTime(LocalDateTime.now());

        Page<Booking> page = new PageImpl<>(List.of(booking), null, 1);

        when(bookingRepository.findByUser_IdOrderByBookingTimeDesc(eq(user.getId()), isNull()))
                .thenReturn(page);

        List<Booking> results = bookingService.getBookingsByUser(user);

        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(4L, results.get(0).getId());

        verify(bookingRepository, times(1))
                .findByUser_IdOrderByBookingTimeDesc(eq(user.getId()), isNull());
    }
}
