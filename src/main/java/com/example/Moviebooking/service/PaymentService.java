package com.example.Moviebooking.service;



import com.example.Moviebooking.model.Booking;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public boolean processPayment(Booking booking, double amount) {
        // Simulate payment success
        return true;
    }
}

