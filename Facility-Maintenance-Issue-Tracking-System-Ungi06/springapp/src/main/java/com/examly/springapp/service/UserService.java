package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public User addUser(User u) { return repo.save(u); }

    public List<User> getAllUsers() { return repo.findAll(); }

    public User getUserById(int id) { return repo.findById(id).orElse(null); }

    public User updateUser(int id, User u) {
        u.setId(id);
        return repo.save(u);
    }

    public Page<User> getUsersPage(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public List<User> getUsersByRole(String role) {
        return repo.findByRole(role);
    }

    public User getUserByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }
}
