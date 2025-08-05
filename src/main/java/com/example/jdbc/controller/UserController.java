package com.example.jdbc.controller;

import com.example.jdbc.dao.UserDao;
import com.example.jdbc.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserDao userDao;

    // CREATE
    @PostMapping
    public String saveUser(@RequestBody User user) {
        userDao.save(user);
        return "User saved!";
    }

    // READ ALL
    @GetMapping
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userDao.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody User user) {
        user.setId(id);
        userDao.update(user);
        return "User updated!";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        userDao.deleteById(id);
        return "User deleted!";
    }
}
