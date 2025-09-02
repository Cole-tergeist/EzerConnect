package com.techelevator.controller;

import com.techelevator.dao.RsvpDao;
import com.techelevator.model.Event;
import com.techelevator.model.Rsvp;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/rsvps")
public class RsvpController {

    private final RsvpDao rsvpDao;

    public RsvpController(RsvpDao rsvpDao) {
        this.rsvpDao = rsvpDao;
    }

    @PostMapping
    public void addRsvp(@RequestBody Rsvp rsvp) {
        rsvpDao.addRsvp(rsvp);
    }

    @GetMapping("/user/{userId}")
    public List<Event> getMyRsvps(@PathVariable int userId) {
        return rsvpDao.getEventsByUserId(userId);
    }

    @GetMapping("/all")
    public List<Rsvp> getAllRsvps() {
        return rsvpDao.getAllRsvps();
    }

    @PutMapping("/{id}")
    public void updateRsvp(@PathVariable int id, @RequestBody Rsvp rsvp) {
        rsvp.setId(id); // make sure the ID is assigned
        rsvpDao.updateRsvp(rsvp);
    }

    @DeleteMapping("/{id}")
    public void deleteRsvp(@PathVariable int id) {
        rsvpDao.deleteRsvp(id);
    }
}
