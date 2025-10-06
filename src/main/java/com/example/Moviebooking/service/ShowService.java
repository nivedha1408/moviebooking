package com.example.Moviebooking.service;



import com.example.Moviebooking.model.Show;
import com.example.Moviebooking.repository.ShowRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService {

    private final ShowRepository showRepository;



    public Show findById(Long id) {
        Optional<Show> show = showRepository.findById(id);
        return show.orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
    }


    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public Show addShow(Show show) {
        return showRepository.save(show);
    }

    public Show getShowById(Long id) {
        return showRepository.findById(id).orElse(null);
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public List<Show> getShowsByMovieId(Long movieId) {
        Page<Show> showsPage =  showRepository.findByMovie_Id(movieId, null);
        return showsPage.getContent(); // or custom query
    }

    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }

    public Show updateShow(Long id, Show updatedShow) {
        Optional<Show> optionalShow = showRepository.findById(id);

        if (optionalShow.isPresent()) {
            Show existingShow = optionalShow.get();
            existingShow.setMovie(updatedShow.getMovie());
            existingShow.setTheater(updatedShow.getTheater());
            existingShow.setShowTime(updatedShow.getShowTime());
            existingShow.setAvailableSeats(updatedShow.getAvailableSeats());
            existingShow.setPrice(updatedShow.getPrice());

            return showRepository.save(existingShow);
        }

        return null;
    }




}

