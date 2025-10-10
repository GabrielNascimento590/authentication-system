package com.example.authentication_system.service;

import com.example.authentication_system.model.User;
import com.example.authentication_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public User getAllByid(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User update(Long id, User userdetails) {
        User user = getAllByid(id);
        user.setUsername(userdetails.getUsername());
        user.setPassword(userdetails.getPassword());
        user.setRole(userdetails.getRole());
        return userRepository.save(user);
    }

    public void delete(Long id) {
        User user = getAllByid(id);
        userRepository.delete(user);

    }

}


