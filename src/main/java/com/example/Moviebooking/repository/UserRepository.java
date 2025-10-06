package com.example.Moviebooking.repository;

import com.example.Moviebooking.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    /**
     * Fetch user with bookings eagerly (useful for "My Bookings" page).
     */
    @EntityGraph(attributePaths = {"bookings", "bookings.seat", "bookings.seat.show", "bookings.seat.show.movie", "bookings.seat.show.theater"})
    Optional<User> findWithBookingsById(Long id);

    Page<User> findAllByRole(String role, Pageable pageable);
}
