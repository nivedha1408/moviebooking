package com.example.Moviebooking.service;



import com.example.Moviebooking.model.Seat;
import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final ShowService showService;


    public List<Seat> getSeatsByIds(List<Long> seatIds) {

        return seatRepository.findByIdIn(seatIds);
    }





    public boolean existsByShow(Show show) {
        return seatRepository.existsByShow(show);  // ✅ Calls repository
    }

    public void initializeSeatsForShow(Show show) {
        if (existsByShow(show)) return;  // Already populated

        List<Seat> seats = new ArrayList<>();
        for (char row = 'A'; row <= 'E'; row++) {
            for (int num = 1; num <= 10; num++) {
                Seat seat = new Seat();
                seat.setSeatNumber(row + String.valueOf(num));
                seat.setAvailable(true);
                seat.setShow(show);
                seats.add(seat);
            }
        }
        seatRepository.saveAll(seats);
    }








    public List<Seat> findAvailableSeatsByShowId(Long showId) {
        return seatRepository.findByShowIdAndAvailableTrue(showId);
    }



    public SeatService(SeatRepository seatRepository, ShowService showService) {
        this.seatRepository = seatRepository;
        this.showService = showService;
    }

    public List<Seat> getAvailableSeatsByShow(Long showId) {
        return seatRepository.findByShow_IdAndAvailableTrueOrderBySeatNumberAsc(showId);
    }

    public List<Seat> getAllSeatsByShow(Long showId) {
        return seatRepository.findByShow_IdOrderBySeatNumberAsc(showId);
    }

    public Seat addSeatToShow(Long showId, Seat seat) {
        Show show = showService.getShowById(showId);
        seat.setShow(show);
        seat.setAvailable(true);
        return seatRepository.save(seat);
    }

    public void deleteSeat(Long seatId) {
        seatRepository.deleteById(seatId);
    }

    @Transactional
    public List<Seat> lockSeatsForShow(Long showId, List<Long> seatIds) {
        List<Seat> seats = seatRepository.lockAllByIds(seatIds);
        for (Seat seat : seats) {
            if (!seat.isAvailable()) {
                throw new RuntimeException("Seat " + seat.getSeatNumber() + " is already booked.");
            }
            seat.setAvailable(false); // lock seat
            seatRepository.save(seat);
        }
        return seats;
    }

    public List<Seat> getLockedSeatsByShow(Long showId) {
        return seatRepository.findByShow_IdOrderBySeatNumberAsc(showId);
    }
}

