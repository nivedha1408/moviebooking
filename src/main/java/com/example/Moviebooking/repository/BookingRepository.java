package com.example.Moviebooking.repository;



import com.example.Moviebooking.model.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    /**
     * For user "My Bookings" page: eager fetch associations to avoid N+1.
     */
    @EntityGraph(attributePaths = {"seat", "seat.show", "seat.show.movie", "seat.show.theater"})
    Page<Booking> findByUser_IdOrderByBookingTimeDesc(Long userId, Pageable pageable);

    /**
     * Find active bookings for a given seat (to prevent duplicates at business layer).
     * status examples: "BOOKED", "CANCELLED", "PAYMENT_PENDING"
     */
    List<Booking> findBySeats_IdAndStatusIn(Long seatId, List<String> statuses);

    /**
     * Find bookings in a time range (for reports/analytics).
     */
    Page<Booking> findByBookingTimeBetween(LocalDateTime from, LocalDateTime to, Pageable pageable);

    long countByStatus(String status);

    boolean existsBySeats_IdAndStatus(Long seatId, String status);
}

