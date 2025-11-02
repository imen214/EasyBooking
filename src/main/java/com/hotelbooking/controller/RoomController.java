package com.hotelbooking.controller;
import com.hotelbooking.entity.Room;
import com.hotelbooking.service.RoomService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    private final RoomService service;
    public RoomController(RoomService service) {
        this.service = service;
    }
    @GetMapping
    public List<Room> getAll() {
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Room getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @PostMapping
    public Room save(@RequestBody Room room) {
        return service.save(room);
    }
    @PutMapping("/{id}")
    public Room update(@PathVariable Long id, @RequestBody Room r) {
        r.setId(id);
        return service.save(r);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
