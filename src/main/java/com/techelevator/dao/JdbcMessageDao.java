package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Message;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcMessageDao implements MessageDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcMessageDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Message createMessage(Message message) {
        String sql = "INSERT INTO messages (sender_id, receiver_id, message_text, timestamp) VALUES (?, ?, ?, ?) RETURNING message_id";
        try {
            Integer messageId = jdbcTemplate.queryForObject(sql, Integer.class,
                    message.getSenderId(), message.getReceiverId(), message.getMessageText(),
                    LocalDateTime.now());
            return getMessageById(messageId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    Message getMessageById(int messageId) {
        Message message = null;
        String sql = "SELECT * FROM messages WHERE message_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, messageId);
            if (results.next()) {
                message = mapRowToMessage(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return message;
    }

    @Override
    public List<Message> getMessagesBetweenUsers(int senderId, int receiverId) {
        List<Message> messages = new ArrayList<>();
        String sql = "SELECT * FROM messages WHERE (sender_id = ? AND receiver_id = ?) OR (sender_id = ? AND receiver_id = ?) ORDER BY timestamp";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, senderId, receiverId, receiverId, senderId);
            while (results.next()) {
                messages.add(mapRowToMessage(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return messages;
    }

    @Override
    public List<Message> getMessagesForUser(int userId) {
        List<Message> messages = new ArrayList<>();
        String sql = "SELECT m.*, s.name AS sender_name, r.name AS receiver_name " +
                "FROM messages m " +
                "JOIN users s ON m.sender_id = s.user_id " +
                "JOIN users r ON m.receiver_id = r.user_id " +
                "WHERE m.sender_id = ? OR m.receiver_id = ? " +
                "ORDER BY m.timestamp;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId, userId);
            while (results.next()) {
                messages.add(mapRowToMessage(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return messages;
    }

    @Override
    public boolean deleteMessage(int messageId) {
        String sql = "DELETE FROM messages WHERE message_id = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql, messageId);
            return rowsAffected > 0;
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    private Message mapRowToMessage(SqlRowSet rs) {
        Message message = new Message();
       // message.setSenderName(rs.getString("sender_name"));
       // message.setReceiverName(rs.getString("receiver_name"));
        message.setMessageId(rs.getInt("message_id"));
        message.setSenderId(rs.getInt("sender_id"));
        message.setReceiverId(rs.getInt("receiver_id"));
        message.setMessageText(rs.getString("message_text"));
        message.setTimestamp(rs.getTimestamp("timestamp").toLocalDateTime());
        return message;
    }
}
