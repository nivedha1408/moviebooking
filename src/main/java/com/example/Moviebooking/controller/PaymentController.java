package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.Booking;
import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.model.User;
import com.example.Moviebooking.service.BookingService;
import com.example.Moviebooking.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final BookingService bookingService;
    private final UserService userService;

    public PaymentController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    // Start payment page
    @GetMapping("/start")
    public String startPayment(@RequestParam Long bookingId, Model model, Authentication authentication) {
        // Fetch booking
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking == null) {
            return "redirect:/movies";
        }

        // Ensure only the user who made the booking can pay
        if (authentication != null) {
            String username = authentication.getName();
            User user = userService.getUserByUsername(username);
            if (!booking.getUser().getId().equals(user.getId())) {
                return "redirect:/movies";
            }
        }

        model.addAttribute("booking", booking);

        // Get list of seats from booking
        List<Seat> seats = booking.getSeats(); // ✅ updated
        if (seats != null && !seats.isEmpty()) {
            Show show = seats.get(0).getShow();
            // Example: calculate amount (can replace with real price calculation)
            model.addAttribute("amount", show.getMovie().getRating() * 10);
        } else {
            model.addAttribute("amount", 0);
        }

        return "payment"; // Thymeleaf payment page
    }



    // Payment success callback
    @PostMapping("/success")
    public String paymentSuccess(@RequestParam Long bookingId, Model model) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking != null) {
            bookingService.updateBookingStatus(booking, "BOOKED");
        }
        model.addAttribute("booking", booking);
        return "payment-success"; // payment-success.html
    }

    // Payment failure callback
    @PostMapping("/failure")
    public String paymentFailure(@RequestParam Long bookingId, Model model) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking != null) {
            bookingService.updateBookingStatus(booking, "CANCELLED");
        }
        model.addAttribute("booking", booking);
        return "payment-failure"; // payment-failure.html
    }
}

