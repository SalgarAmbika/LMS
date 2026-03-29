// File: src/main/java/com/library/service/UserService.java

package com.library.service;

import com.library.entity.User;
import com.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ============ CREATE ============

    public User addUser(User user) {
        // Business Rule: Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException(
                    "User with email '" + user.getEmail() + "' already exists!"
            );
        }
        return userRepository.save(user);
    }

    // ============ READ ============

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with email: " + email));
    }

    // ============ UPDATE ============

    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhone(updatedUser.getPhone());
        return userRepository.save(existingUser);
    }

    // ============ DELETE ============

    public void deleteUser(Long id) {
        // Check if user exists first
        getUserById(id);
        userRepository.deleteById(id);
    }

    public long getUserCount() {
        return userRepository.count();
    }
}