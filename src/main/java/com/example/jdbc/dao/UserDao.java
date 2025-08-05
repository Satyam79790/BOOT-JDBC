package com.example.jdbc.dao;

import com.example.jdbc.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE
    public int save(User user) {
        String sql = "INSERT INTO users (name, email, gender, city) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getGender(), user.getCity());
    }

    // READ ALL
    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new User(
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("gender"),
            rs.getString("city")
        ));
    }

    // READ BY ID
    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) ->
            new User(
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("gender"),
                rs.getString("city")
            )
        );
    }

    // UPDATE
    public int update(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, gender = ?, city = ? WHERE id = ?";
        return jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getGender(), user.getCity(), user.getId());
    }

    // DELETE
    public int deleteById(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
