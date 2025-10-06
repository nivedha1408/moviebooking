package com.example.Moviebooking.repository;



import com.example.Moviebooking.model.Theater;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> {

    boolean existsByNameIgnoreCaseAndLocationIgnoreCase(String name, String location);

    List<Theater> findByLocationContainingIgnoreCase(String locationPart);

    Page<Theater> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

