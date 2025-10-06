package com.example.Moviebooking.service;

import com.example.Moviebooking.model.Movie;
import com.example.Moviebooking.repository.MovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private MovieService movieService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddMovie() {
        // Arrange
        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Inception");

        when(movieRepository.save(movie)).thenReturn(movie);

        // Act
        Movie result = movieService.addMovie(movie);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Inception", result.getTitle());
        verify(movieRepository, times(1)).save(movie);
    }

    @Test
    void testGetMovieById_Found() {
        // Arrange
        Movie movie = new Movie();
        movie.setId(2L);
        movie.setTitle("Avatar");

        when(movieRepository.findById(2L)).thenReturn(Optional.of(movie));

        // Act
        Movie result = movieService.getMovieById(2L);

        // Assert
        assertNotNull(result);
        assertEquals(2L, result.getId());
        assertEquals("Avatar", result.getTitle());
        verify(movieRepository, times(1)).findById(2L);
    }

    @Test
    void testGetMovieById_NotFound() {
        // Arrange
        when(movieRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Movie result = movieService.getMovieById(99L);

        // Assert
        assertNull(result);
        verify(movieRepository, times(1)).findById(99L);
    }

    @Test
    void testGetAllMovies() {
        // Arrange
        Movie movie1 = new Movie();
        movie1.setId(1L);
        movie1.setTitle("Movie 1");

        Movie movie2 = new Movie();
        movie2.setId(2L);
        movie2.setTitle("Movie 2");

        List<Movie> movieList = Arrays.asList(movie1, movie2);
        when(movieRepository.findAll()).thenReturn(movieList);

        // Act
        List<Movie> result = movieService.getAllMovies();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Movie 1", result.get(0).getTitle());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testDeleteMovie() {
        // Arrange
        Long movieId = 5L;

        // Act
        movieService.deleteMovie(movieId);

        // Assert
        verify(movieRepository, times(1)).deleteById(movieId);
    }
}
