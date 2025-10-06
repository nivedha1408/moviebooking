package com.example.Moviebooking.model;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber;

    private boolean available = true;

    @ManyToOne
    private Show show;

    @ManyToMany(mappedBy = "seats")
    private List<Booking> bookings = new ArrayList<>();
}

