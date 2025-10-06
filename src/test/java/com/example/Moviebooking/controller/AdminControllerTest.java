package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.Movie;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.model.Theater;
import com.example.Moviebooking.service.MovieService;
import com.example.Moviebooking.service.ShowService;
import com.example.Moviebooking.service.TheaterService;
import com.example.Moviebooking.service.SeatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AdminControllerTest {

    @Mock
    private MovieService movieService;

    @Mock
    private TheaterService theaterService;

    @Mock
    private ShowService showService;

    @Mock
    private SeatService seatService;

    @Mock
    private Model model;

    @InjectMocks
    private AdminController adminController;

    private Movie movie;
    private Theater theater;
    private Show show;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Inception");

        theater = new Theater();
        theater.setId(1L);
        theater.setName("PVR");

        show = new Show();
        show.setId(1L);
    }

    // ==================== MOVIE TESTS ====================

    @Test
    void testListMovies() {
        List<Movie> movies = Arrays.asList(movie);
        when(movieService.getAllMovies()).thenReturn(movies);

        String view = adminController.listMovies(model);
        assertEquals("admin-movies", view);
        verify(model, times(1)).addAttribute("movies", movies);
    }

    @Test
    void testAddMovieForm() {
        String view = adminController.addMovieForm(model);
        assertEquals("admin-movie-form", view);
    }

    @Test
    void testSaveMovie() {
        String view = adminController.saveMovie(movie);
        verify(movieService, times(1)).addMovie(movie);
        assertEquals("redirect:/admin/movies", view);
    }

    @Test
    void testEditMovie() {
        when(movieService.getMovieById(1L)).thenReturn(movie);

        String view = adminController.editMovie(1L, model);
        assertEquals("admin-movie-form", view);
        verify(model).addAttribute("movie", movie);
    }

    @Test
    void testDeleteMovie() {
        String view = adminController.deleteMovie(1L);
        verify(movieService).deleteMovie(1L);
        assertEquals("redirect:/admin/movies", view);
    }

    // ==================== THEATER TESTS ====================

    @Test
    void testListTheaters() {
        List<Theater> theaters = Arrays.asList(theater);
        when(theaterService.getAllTheaters()).thenReturn(theaters);

        String view = adminController.listTheaters(model);
        assertEquals("admin-theaters", view);
        verify(model, times(1)).addAttribute("theaters", theaters);
    }

    @Test
    void testAddTheaterForm() {
        String view = adminController.addTheaterForm(model);
        assertEquals("admin-theater-form", view);
    }

    @Test
    void testSaveTheater() {
        String view = adminController.saveTheater(theater);
        verify(theaterService, times(1)).addTheater(theater);
        assertEquals("redirect:/admin/theaters", view);
    }

    @Test
    void testEditTheater() {
        when(theaterService.getTheaterById(1L)).thenReturn(theater);

        String view = adminController.editTheater(1L, model);
        assertEquals("admin-theater-form", view);
        verify(model).addAttribute("theater", theater);
    }

    @Test
    void testDeleteTheater() {
        String view = adminController.deleteTheater(1L);
        verify(theaterService).deleteTheater(1L);
        assertEquals("redirect:/admin/theaters", view);
    }

    // ==================== SHOW TESTS ====================

    @Test
    void testListShows() {
        List<Show> shows = Arrays.asList(show);
        when(showService.getAllShows()).thenReturn(shows);

        String view = adminController.listShows(model);
        assertEquals("admin-shows", view);
        verify(model).addAttribute("shows", shows);
    }

    @Test
    void testAddShowForm() {
        when(movieService.getAllMovies()).thenReturn(Arrays.asList(movie));
        when(theaterService.getAllTheaters()).thenReturn(Arrays.asList(theater));

        String view = adminController.addShowForm(model);
        assertEquals("admin-show-form", view);
        verify(model).addAttribute(eq("movies"), anyList());
        verify(model).addAttribute(eq("theaters"), anyList());
    }

    @Test
    void testSaveShow() {
        String view = adminController.saveShow(show);
        verify(showService).addShow(show);
        assertEquals("redirect:/admin/shows", view);
    }

    @Test
    void testEditShowForm() {
        when(showService.getShowById(1L)).thenReturn(show);
        when(movieService.getAllMovies()).thenReturn(Arrays.asList(movie));
        when(theaterService.getAllTheaters()).thenReturn(Arrays.asList(theater));

        String view = adminController.editShowForm(1L, model);
        assertEquals("admin-show-form", view);
        verify(model).addAttribute("show", show);
        verify(model).addAttribute(eq("movies"), anyList());
        verify(model).addAttribute(eq("theaters"), anyList());
    }

    @Test
    void testUpdateShow() {
        String view = adminController.updateShow(1L, show);
        verify(showService).updateShow(1L, show);
        assertEquals("redirect:/admin/shows", view);
    }

    @Test
    void testDeleteShow() {
        String view = adminController.deleteShow(1L);
        verify(showService).deleteShow(1L);
        assertEquals("redirect:/admin/shows", view);
    }
}
