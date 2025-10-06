package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.Movie;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.model.Theater;
import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.service.MovieService;
import com.example.Moviebooking.service.ShowService;
import com.example.Moviebooking.service.TheaterService;
import com.example.Moviebooking.service.SeatService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final MovieService movieService;
    private final TheaterService theaterService;
    private final ShowService showService;
    private final SeatService seatService;

    public AdminController(MovieService movieService, TheaterService theaterService,
                           ShowService showService, SeatService seatService) {
        this.movieService = movieService;
        this.theaterService = theaterService;
        this.showService = showService;
        this.seatService = seatService;
    }

    // ==================== MOVIES ====================
    @GetMapping("/movies")
    public String listMovies(Model model) {
        System.out.println("Accessed /admin/movies/add");
        List<Movie> movies = movieService.getAllMovies();
        model.addAttribute("movies", movies);
        return "admin-movies"; // admin-movies.html
    }

    @GetMapping("/movies/add")
    public String addMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "admin-movie-form"; // create/edit form
    }

    @PostMapping("/movies/save")
    public String saveMovie(@ModelAttribute("movie") Movie movie) {
        movieService.addMovie(movie);
        return "redirect:/admin/movies";
    }

    @GetMapping("/movies/edit/{id}")
    public String editMovie(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) return "redirect:/admin/movies";
        model.addAttribute("movie", movie);
        return "admin-movie-form";
    }

    @GetMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/admin/movies";
    }

    // ==================== THEATERS ====================
    @GetMapping("/theaters")
    public String listTheaters(Model model) {
        List<Theater> theaters = theaterService.getAllTheaters();
        model.addAttribute("theaters", theaters);
        return "admin-theaters"; // admin-theaters.html
    }

    @GetMapping("/theaters/add")
    public String addTheaterForm(Model model) {
        model.addAttribute("theater", new Theater());
        return "admin-theater-form";
    }

    @PostMapping("/theaters/save")
    public String saveTheater(@ModelAttribute("theater") Theater theater) {
        theaterService.addTheater(theater);
        return "redirect:/admin/theaters";
    }

    @GetMapping("/theaters/edit/{id}")
    public String editTheater(@PathVariable Long id, Model model) {
        Theater theater = theaterService.getTheaterById(id);
        if (theater == null) return "redirect:/admin/theaters";
        model.addAttribute("theater", theater);
        return "admin-theater-form";
    }

    @GetMapping("/theaters/delete/{id}")
    public String deleteTheater(@PathVariable Long id) {
        theaterService.deleteTheater(id);
        return "redirect:/admin/theaters";
    }

    // ==================== SHOWS ====================
    @GetMapping("/shows")
    public String listShows(Model model) {
        List<Show> shows = showService.getAllShows();
        model.addAttribute("shows", shows);
        return "admin-shows"; // admin-shows.html
    }

    @GetMapping("/shows/add")
    public String addShowForm(Model model) {
        model.addAttribute("show", new Show());
        model.addAttribute("movies", movieService.getAllMovies());
        model.addAttribute("theaters", theaterService.getAllTheaters());
        return "admin-show-form";
    }

    @PostMapping("/shows/save")
    public String saveShow(@ModelAttribute("show") Show show) {
        showService.addShow(show);
        return "redirect:/admin/shows";

    }

    @GetMapping("shows/edit/{id}")
    public String editShowForm(@PathVariable Long id, Model model) {
        Show show = showService.getShowById(id);
        List<Movie> movies = movieService.getAllMovies();
        List<Theater> theaters = theaterService.getAllTheaters();

        model.addAttribute("show", show);
        model.addAttribute("movies", movies);
        model.addAttribute("theaters", theaters);

        return "admin-show-form"; // same form can be used for update
    }

    //  Update show
    @PostMapping("shows/update/{id}")
    public String updateShow(@PathVariable Long id, @ModelAttribute("show") Show updatedShow) {
        showService.updateShow(id, updatedShow);
        return "redirect:/admin/shows";
    }

    //  Delete show
    @GetMapping("shows/delete/{id}")
    public String deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return "redirect:/admin/shows";
    }
}

