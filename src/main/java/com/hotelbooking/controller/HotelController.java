package com.hotelbooking.controller;
import com.hotelbooking.entity.Hotel;
import com.hotelbooking.service.HotelService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*")
public class HotelController {
    private final HotelService service;
    public HotelController(HotelService service) {
        this.service = service;
    }
    @GetMapping
    public List<Hotel> getAll() { return service.getAll(); }
    @GetMapping("/{id}")
    public Hotel getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping
    public Hotel save(@RequestBody Hotel hotel) { return service.save(hotel); }

    @PutMapping("/{id}")
    public Hotel update(@PathVariable Long id, @RequestBody Hotel h) {
        h.setId(id);
        return service.save(h);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

