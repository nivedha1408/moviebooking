package com.example.Moviebooking.repository;



import com.example.Moviebooking.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    boolean existsByTitleIgnoreCase(String title);

    @EntityGraph(attributePaths = {"shows"})
    List<Movie> findDistinctByGenreIgnoreCaseOrderByRatingDesc(String genre);

    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Movie> findByGenreIgnoreCase(String genre, Pageable pageable);

    /**
     * For home page "Top Rated".
     */
    List<Movie> findTop10ByOrderByRatingDesc();

    /**
     * For listing with optional filters (pass nulls as needed).
     * Spring Data handles null parameters in SpEL only via @Query; here we keep simple, add custom in service if needed.
     */
}

