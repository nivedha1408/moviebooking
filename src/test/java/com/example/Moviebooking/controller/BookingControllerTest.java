package com.example.Moviebooking.controller;


import com.example.Moviebooking.model.*;
import com.example.Moviebooking.service.BookingService;
import com.example.Moviebooking.service.SeatService;
import com.example.Moviebooking.service.ShowService;
import com.example.Moviebooking.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class BookingControllerTest {

    @Mock
    private BookingService bookingService;

    @Mock
    private ShowService showService;

    @Mock
    private SeatService seatService;

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private BookingController bookingController;

    private Show show;
    private User user;
    private Seat seat;
    private Booking booking;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        show = new Show();
        show.setId(1L);

        user = new User();
        user.setId(1L);
        user.setUsername("testuser");

        seat = new Seat();
        seat.setId(101L);

        booking = new Booking();
        booking.setId(1001L);
        booking.setShow(show);
    }

    // ✅ 1. Test showSeatSelection()
    @Test
    void testShowSeatSelection_Success() {
        when(showService.findById(1L)).thenReturn(show);
        when(seatService.findAvailableSeatsByShowId(1L)).thenReturn(Arrays.asList(seat));

        String view = bookingController.showSeatSelection(1L, model);

        assertEquals("seat-selection", view);
        verify(model).addAttribute("show", show);
        verify(model).addAttribute("availableSeats", Arrays.asList(seat));
    }

    @Test
    void testShowSeatSelection_RedirectIfShowNotFound() {
        when(showService.findById(1L)).thenReturn(null);
        String view = bookingController.showSeatSelection(1L, model);
        assertEquals("redirect:/movies", view);
    }

    // ✅ 2. Test createBooking()
    @Test
    void testCreateBooking_NoAuthentication() {
        String view = bookingController.createBooking(1L, Arrays.asList(101L), null);
        assertEquals("redirect:/login", view);
    }

    @Test
    void testCreateBooking_NoSeatsSelected() {
        when(authentication.getName()).thenReturn("testuser");
        String view = bookingController.createBooking(1L, List.of(), authentication);
        assertEquals("redirect:/seats/select/1?error=Please select at least one seat", view);
    }

    @Test
    void testCreateBooking_Success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.getUserByUsername("testuser")).thenReturn(user);
        when(showService.getShowById(1L)).thenReturn(show);
        when(seatService.getSeatsByIds(Arrays.asList(101L))).thenReturn(Arrays.asList(seat));
        when(bookingService.createBooking(show, user, Arrays.asList(seat))).thenReturn(booking);

        String view = bookingController.createBooking(1L, Arrays.asList(101L), authentication);

        assertEquals("redirect:/booking/confirm?bookingId=1001", view);
    }

    // ✅ 3. Test confirmBooking()
    @Test
    void testConfirmBooking_Success() {
        when(bookingService.getBookingById(1001L)).thenReturn(booking);
        when(seatService.getLockedSeatsByShow(1L)).thenReturn(Arrays.asList(seat));

        String view = bookingController.confirmBooking(1001L, model);

        assertEquals("booking-confirm", view);
        verify(model).addAttribute("booking", booking);
        verify(model).addAttribute("show", show);
        verify(model).addAttribute("seats", Arrays.asList(seat));
    }

    @Test
    void testConfirmBooking_RedirectIfInvalid() {
        when(bookingService.getBookingById(1001L)).thenReturn(null);
        String view = bookingController.confirmBooking(1001L, model);
        assertEquals("redirect:/movies", view);
    }

    // ✅ 4. Test bookingHistory()
    @Test
    void testBookingHistory_NoAuthentication() {
        String view = bookingController.bookingHistory(null, model);
        assertEquals("redirect:/login", view);
    }

    @Test
    void testBookingHistory_Success() {
        List<Booking> bookings = Arrays.asList(booking);

        when(authentication.getName()).thenReturn("testuser");
        when(userService.getUserByUsername("testuser")).thenReturn(user);
        when(bookingService.getBookingsByUser(user)).thenReturn(bookings);

        String view = bookingController.bookingHistory(authentication, model);

        assertEquals("booking-history", view);
        verify(model).addAttribute("bookings", bookings);
    }
}

