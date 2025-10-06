package com.example.Moviebooking.repository;



import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByIdIn(List<Long> ids);

    List<Seat> findByShowIdAndAvailableTrue(Long showId);


    boolean existsByShow(Show show);

    /**
     * List all seats for a show ordered by seat number (e.g., A1, A2...).
     */
    List<Seat> findByShow_IdOrderBySeatNumberAsc(Long showId);

    /**
     * Quickly get only available seats for UI rendering.
     */
    List<Seat> findByShow_IdAndAvailableTrueOrderBySeatNumberAsc(Long showId);

    /**
     * Pessimistically lock a seat row to avoid double booking.
     * This should be called inside a @Transactional service method.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Seat s where s.id = :seatId")
    Optional<Seat> lockById(Long seatId);

    /**
     * Bulk lock seats by IDs (order must be deterministic in service).
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Seat s where s.id in :seatIds")
    List<Seat> lockAllByIds(List<Long> seatIds);

    /**
     * Mark seat availability (useful for cancellations/timeouts).
     */
    @Transactional
    @Modifying
    @Query("update Seat s set s.available = :available where s.id = :seatId")
    int updateAvailability(Long seatId, boolean available);

    /**
     * Sanity check: count of available seats for a show.
     */
    long countByShow_IdAndAvailableTrue(Long showId);

    boolean existsByShow_IdAndSeatNumberIgnoreCase(Long showId, String seatNumber);
}

