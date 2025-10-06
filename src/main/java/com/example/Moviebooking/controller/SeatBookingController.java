package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.service.SeatService;
import com.example.Moviebooking.service.ShowService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SeatBookingController {

    private final ShowService showService;
    private final SeatService seatService;

    public SeatBookingController(ShowService showService, SeatService seatService) {
        this.showService = showService;
        this.seatService = seatService;
    }

    // Show seats for a specific show
    @GetMapping("/shows/{showId}/seats")
    public String showSeatSelection(@PathVariable Long showId, Model model) {
        Show show = showService.getShowById(showId);
        if (show == null) {
            return "redirect:/movies";
        }

        List<Seat> seats = seatService.getAvailableSeatsByShow(showId);
        model.addAttribute("show", show);
        model.addAttribute("seats", seats);
        return "seats";  // maps to seats.html
    }

    // Lock/select seats (proceed to booking page)
    @PostMapping("/shows/{showId}/seats/select")
    public String selectSeats(@PathVariable Long showId,
                              @RequestParam List<Long> seatIds,
                              Model model) {

        Show show = showService.getShowById(showId);
        if (show == null || seatIds == null || seatIds.isEmpty()) {
            return "redirect:/shows/" + showId + "/seats";
        }

        List<Seat> selectedSeats = seatService.lockSeatsForShow(showId, seatIds);

        model.addAttribute("show", show);
        model.addAttribute("selectedSeats", selectedSeats);

        // Redirect to booking confirmation page
        return "redirect:/booking/confirm?showId=" + showId;
    }
}

