package com.techelevator.dao;

import com.techelevator.model.Event;
import com.techelevator.model.Rsvp;

import java.util.List;

public interface RsvpDao {
    void addRsvp(Rsvp rsvp);
    List<Event> getEventsByUserId(int userId);
    List<Rsvp> getAllRsvps();
    void updateRsvp(Rsvp rsvp);
    void deleteRsvp(int rsvpId);
}
