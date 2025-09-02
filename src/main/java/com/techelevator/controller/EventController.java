package com.techelevator.controller;

import com.techelevator.dao.EventDao;
import com.techelevator.model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "*")
public class EventController {

    private final EventDao eventDao;

    public EventController(EventDao eventDao) {
        this.eventDao = eventDao;
    }

    @GetMapping("")
    public List<Event> getAllEvents() {
        return eventDao.findByType("event");
    }

    @PostMapping("/events/{eventId}/rsvp")
    public void rsvpToEvent(@PathVariable int eventId, @RequestBody Map<String, Integer> payload) {
        int userId = payload.get("userId");
        eventDao.addRsvp(eventId, userId);
    }


    @GetMapping("/classes")
    public List<Event> getClasses() {
        return eventDao.findByType("class");
    }


}
