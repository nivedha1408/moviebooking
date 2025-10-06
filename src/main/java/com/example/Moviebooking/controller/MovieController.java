package com.example.Moviebooking.controller;





import com.example.Moviebooking.model.Movie;

import com.example.Moviebooking.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Home page redirects to movies page
    @GetMapping("/")
    public String home() {
        return "redirect:/movies";
    }

    // List all movies
    @GetMapping("/movies")
    public String listMovies(Model model) {
        List<Movie> movies = movieService.getAllMovies();
        model.addAttribute("movies", movies);
        return "movies";  // maps to movies.html
    }

    // Optional: Movie details page
    @GetMapping("/movies/{id}")
    public String movieDetails(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            return "redirect:/movies";  // or an error page
        }
        model.addAttribute("movie", movie);
        return "movie-details";  // maps to movie-details.html (create if needed)
    }
}

