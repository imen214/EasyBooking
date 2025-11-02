package com.hotelbooking.controller;
import com.hotelbooking.entity.Reservation;
import com.hotelbooking.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }
    @GetMapping
    public List<Reservation> getAll() {
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @PostMapping
    public Reservation save(@RequestBody Reservation reservation) {
        return service.save(reservation);
    }
    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation r) {
        r.setId(id);
        return service.save(r);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
