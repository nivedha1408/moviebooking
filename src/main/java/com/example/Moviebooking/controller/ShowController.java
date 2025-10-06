package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.Movie;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.service.MovieService;
import com.example.Moviebooking.service.ShowService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ShowController {

    private final ShowService showService;
    private final MovieService movieService;

    public ShowController(ShowService showService, MovieService movieService) {
        this.showService = showService;
        this.movieService = movieService;
    }

    // List all shows for a selected movie
    @GetMapping("/movies/{movieId}/shows")
    public String listShowsByMovie(@PathVariable Long movieId, Model model) {
        Movie movie = movieService.getMovieById(movieId);
        if (movie == null) {
            return "redirect:/movies";  // movie not found
        }
        List<Show> shows = showService.getShowsByMovieId(movieId);
        model.addAttribute("movie", movie);
        model.addAttribute("shows", shows);
        return "shows";  // maps to shows.html
    }

    // (Optional) View specific show details
    @GetMapping("/shows/{showId}")
    public String showDetails(@PathVariable Long showId, Model model) {
        Show show = showService.getShowById(showId);
        if (show == null) {
            return "redirect:/movies";
        }
        model.addAttribute("show", show);
        model.addAttribute("movie", show.getMovie());
        model.addAttribute("theater", show.getTheater());
        return "show-details";  // create show-details.html if needed
    }
}

