package com.example.Moviebooking.repository;



import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {




    /**
     * Find shows for a movie in a theater within a time window.
     */
    List<Show> findByMovie_IdAndTheater_IdAndShowTimeBetween(Long movieId, Long theaterId,
                                                             LocalDateTime start, LocalDateTime end);

    /**
     * Find all shows in a theater on a day.
     */
    List<Show> findByTheater_IdAndShowTimeBetween(Long theaterId, LocalDateTime start, LocalDateTime end);

    /**
     * Eagerly fetch movie/theater for listing pages.
     */
    @EntityGraph(attributePaths = {"movie", "theater"})
    Page<Show> findByMovie_Id(Long movieId, Pageable pageable);

    @EntityGraph(attributePaths = {"movie", "theater"})
    Page<Show> findByTheater_Id(Long theaterId, Pageable pageable);

    /**
     * Count how many seats belong to the show (via mapped seats).
     */
    @Query("select count(s.id) from Seat s where s.show.id = :showId")
    long countSeatsByShowId(Long showId);

    /**
     * Count how many seats are still available for a show.
     */
    @Query("select count(s.id) from Seat s where s.show.id = :showId and s.available = true")
    long countAvailableSeatsByShowId(Long showId);
}

