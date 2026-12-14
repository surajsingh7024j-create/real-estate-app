package com.landandplot.real_estate.Service;

import com.landandplot.real_estate.Entity.UserEntity;
import com.landandplot.real_estate.Repository.UserRepository;
import com.landandplot.real_estate.dto.UpdateProfileRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found: " + id));
    }

    public UserEntity getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found"));
    }

    @Transactional
    public UserEntity updateProfile(
            Long userId,
            UpdateProfileRequest request) {

        UserEntity user = getUserById(userId);

        if (request.getFullName() != null
                && !request.getFullName().isBlank()) {
            user.setName(request.getFullName());
        }

        if (request.getNumber() != null) {
            user.setPhoneNumber(request.getNumber());
        }

        return userRepository.save(user);
    }
}