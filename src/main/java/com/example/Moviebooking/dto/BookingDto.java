package com.example.Moviebooking.dto;


import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {

    private Long id;
    private Long userId;
    private Long showId;
    private List<Long> seatIds;
    private String status; // PAYMENT_PENDING, BOOKED, CANCELLED
    private LocalDateTime bookingTime;
}
