package com.hotelbooking.service;
import com.hotelbooking.entity.Room;
import com.hotelbooking.repository.RoomRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class RoomService {
    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public List<Room> getAll() { return repo.findAll(); }
    public Room getById(Long id) { return repo.findById(id).orElse(null); }
    public Room save(Room r) { return repo.save(r); }
    public void delete(Long id) { repo.deleteById(id); }
}
