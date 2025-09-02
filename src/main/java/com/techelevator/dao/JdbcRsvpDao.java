package com.techelevator.dao;

import com.techelevator.model.Event;
import com.techelevator.model.Rsvp;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JdbcRsvpDao implements RsvpDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcRsvpDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addRsvp(Rsvp rsvp) {
        String sql = "INSERT INTO rsvp (user_id, event_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, rsvp.getUserId(), rsvp.getEventId());
    }

    @Override
    public List<Event> getEventsByUserId(int userId) {
        String sql = "SELECT e.* FROM rsvp r JOIN events e ON r.event_id = e.id WHERE r.user_id = ?";
        return jdbcTemplate.query(sql, new EventRowMapper(), userId);
    }

    @Override
    public List<Rsvp> getAllRsvps() {
        String sql = "SELECT * FROM rsvp";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Rsvp r = new Rsvp();
            r.setId(rs.getInt("id"));
            r.setUserId(rs.getInt("user_id"));
            r.setEventId(rs.getInt("event_id"));
            r.setTimestamp(rs.getTimestamp("timestamp").toLocalDateTime());
            return r;
        });
    }

    @Override
    public void updateRsvp(Rsvp rsvp) {
        String sql = "UPDATE rsvp SET user_id = ?, event_id = ?, timestamp = CURRENT_TIMESTAMP WHERE id = ?";
        jdbcTemplate.update(sql, rsvp.getUserId(), rsvp.getEventId(), rsvp.getId());
    }

    @Override
    public void deleteRsvp(int rsvpId) {
        String sql = "DELETE FROM rsvp WHERE id = ?";
        jdbcTemplate.update(sql, rsvpId);
    }

}
