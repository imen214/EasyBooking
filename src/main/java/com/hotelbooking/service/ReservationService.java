package com.hotelbooking.service;
import com.hotelbooking.entity.Reservation;
import com.hotelbooking.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository repo;

    public ReservationService(ReservationRepository repo) {
        this.repo = repo;
    }

    public List<Reservation> getAll() { return repo.findAll(); }
    public Reservation getById(Long id) { return repo.findById(id).orElse(null); }
    public Reservation save(Reservation r) { return repo.save(r); }
    public void delete(Long id) { repo.deleteById(id); }
}