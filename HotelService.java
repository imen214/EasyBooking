package com.hotelbooking.service;
import com.hotelbooking.entity.Hotel;
import com.hotelbooking.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class HotelService {
    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }
    public List<Hotel> getAll() { return repo.findAll(); }
    public Hotel getById(Long id) { return repo.findById(id).orElse(null); }
    public Hotel save(Hotel h) { return repo.save(h); }
    public void delete(Long id) { repo.deleteById(id); }
}