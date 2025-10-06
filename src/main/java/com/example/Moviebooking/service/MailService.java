package com.example.Moviebooking.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Send a simple text email
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("your-email@gmail.com"); // same as spring.mail.username
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to send email to " + to);
        }
    }

    // Send booking confirmation
    public void sendBookingConfirmation(String to, String userName, String movieName, String showTime, String seatNumber) {
        String subject = "Booking Confirmation - Movie Ticket";
        String body = "Hello " + userName + ",\n\n" +
                "Your booking is confirmed!\n" +
                "Movie: " + movieName + "\n" +
                "Showtime: " + showTime + "\n" +
                "Seat: " + seatNumber + "\n\n" +
                "Thank you for booking with us!\n\n" +
                "Movie Booking App Team";

        sendEmail(to, subject, body);
    }

    // Send booking cancellation
    public void sendBookingCancellation(String to, String userName, String movieName, String showTime, String seatNumber) {
        String subject = "Booking Cancellation - Movie Ticket";
        String body = "Hello " + userName + ",\n\n" +
                "Your booking has been cancelled.\n" +
                "Movie: " + movieName + "\n" +
                "Showtime: " + showTime + "\n" +
                "Seat: " + seatNumber + "\n\n" +
                "Movie Booking App Team";

        sendEmail(to, subject, body);
    }
}

