package com.example.Moviebooking.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ShowDto {
    private Long id;
    private Long movieId;
    private Long theaterId;
    private LocalDateTime showTime;
    private double price;
}
