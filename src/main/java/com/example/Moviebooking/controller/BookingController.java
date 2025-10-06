package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.*;
import com.example.Moviebooking.service.BookingService;
import com.example.Moviebooking.service.SeatService;
import com.example.Moviebooking.service.ShowService;
import com.example.Moviebooking.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final ShowService showService;
    private final SeatService seatService;
    private final UserService userService;

    public BookingController(BookingService bookingService, ShowService showService,
                             SeatService seatService, UserService userService) {
        this.bookingService = bookingService;
        this.showService = showService;
        this.seatService = seatService;
        this.userService = userService;
    }

    // 1. Seat Selection Page
    @GetMapping("/seats/select/{showId}")
    public String showSeatSelection(@PathVariable Long showId, Model model) {
        Show show = showService.findById(showId);
        if (show == null) return "redirect:/movies";

        List<Seat> availableSeats = seatService.findAvailableSeatsByShowId(showId);


        model.addAttribute("show", show);
        model.addAttribute("availableSeats", availableSeats);
        return "seat-selection";
    }

    // 2. Create Booking (after selecting seats)
    @PostMapping("/booking/create")
    public String createBooking(@RequestParam Long showId,
                                @RequestParam List<Long> seatIds,
                                Authentication authentication) {
        if (authentication == null) return "redirect:/login";

        if (seatIds == null || seatIds.isEmpty()) {
            return "redirect:/seats/select/" + showId + "?error=Please select at least one seat";
        }


        User user = userService.getUserByUsername(authentication.getName());
        Show show = showService.getShowById(showId);

        List<Seat> selectedSeats = seatService.getSeatsByIds(seatIds);

        Booking booking = bookingService.createBooking(show, user, selectedSeats);

        // Redirect to booking confirmation page with bookingId
        return "redirect:/booking/confirm?bookingId=" + booking.getId();
    }

    // 3. Booking Confirmation Page
    @GetMapping("/booking/confirm")
    public String confirmBooking(@RequestParam Long bookingId, Model model) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking == null || booking.getShow() == null)
            return "redirect:/movies";

        List<Seat> lockedSeats = seatService.getLockedSeatsByShow(booking.getShow().getId());

        model.addAttribute("booking", booking);
        model.addAttribute("show", booking.getShow());
        model.addAttribute("seats", lockedSeats);

        return "booking-confirm"; // maps to booking-confirm.html
    }

    // 4. User Booking History
    @GetMapping({"/booking/history", "/user/bookings"})
    public String bookingHistory(Authentication authentication, Model model) {
        if (authentication == null) return "redirect:/login";

        User user = userService.getUserByUsername(authentication.getName());
        List<Booking> bookings = bookingService.getBookingsByUser(user);

        model.addAttribute("bookings", bookings);
        return "booking-history";
    }
}



