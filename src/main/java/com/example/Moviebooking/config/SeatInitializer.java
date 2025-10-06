package com.example.Moviebooking.config;

import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.service.SeatService;
import com.example.Moviebooking.service.ShowService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class SeatInitializer implements CommandLineRunner {

    private final ShowService showService;
    private final SeatService seatService;

    public SeatInitializer(ShowService showService, SeatService seatService) {
        this.showService = showService;
        this.seatService = seatService;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Show> shows = showService.getAllShows(); // Make sure this method exists
        for (Show show : shows) {
            seatService.initializeSeatsForShow(show);
        }
        System.out.println("Seats initialized for all shows!");
    }
}

