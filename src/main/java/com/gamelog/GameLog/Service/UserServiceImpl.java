/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Exception.InvalidCredentialsException;
import com.gamelog.GameLog.Exception.ResourceNotFoundException;
import com.gamelog.GameLog.Repository.UserRepository;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author johan
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User save(User pUser) {
        if (pUser.getName() == null || pUser.getEmail() == null || pUser.getPassword() == null) {
            throw new IllegalArgumentException("User must include name, email and password");
        }
        if (pUser.getEmail() != null && userRepository.existsByEmail(pUser.getEmail())) {
            throw new IllegalArgumentException("A user with email " + pUser.getEmail() + " already exists");
        }
        pUser.setPassword(passwordEncoder.encode(pUser.getPassword()));
        return userRepository.save(pUser);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Integer pUserId) {
        User lUser = userRepository.findById(pUserId).orElseThrow(
                () -> {
                    throw new ResourceNotFoundException("User with ID "+pUserId+" not found");
                });
        return lUser;
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("User with email " + email + " not found"));
    }

    @Override
    public User authenticate(String email, String password) {
        User user = findByEmail(email);
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        if (user.getPassword() != null && user.getPassword().equals(password)) {
            user.setPassword(passwordEncoder.encode(password));
            return userRepository.save(user);
        }
        throw new InvalidCredentialsException("Invalid email or password");
    }

    @Override
    public void deleteById(Integer pUserId) {
        userRepository.deleteById(pUserId);
    }

    @Override
    public User update(User pUser) {
        User existingUser = findById(pUser.getUserId());
        if (pUser.getEmail() != null && !pUser.getEmail().equals(existingUser.getEmail()) && userRepository.existsByEmail(pUser.getEmail())) {
            throw new IllegalArgumentException("A user with email " + pUser.getEmail() + " already exists");
        }
        if (pUser.getName() == null) {
            pUser.setName(existingUser.getName());
        }
        if (pUser.getEmail() == null) {
            pUser.setEmail(existingUser.getEmail());
        }
        if (pUser.getPassword() == null) {
            pUser.setPassword(existingUser.getPassword());
        } else if (!pUser.getPassword().startsWith("$2a$") && !pUser.getPassword().startsWith("$2b$") && !pUser.getPassword().startsWith("$2y$")) {
            pUser.setPassword(passwordEncoder.encode(pUser.getPassword()));
        }
        return userRepository.save(pUser);
    }

}
