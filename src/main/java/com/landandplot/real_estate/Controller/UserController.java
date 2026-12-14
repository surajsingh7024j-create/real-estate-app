package com.landandplot.real_estate.Controller;
import com.landandplot.real_estate.Entity.UserEntity;
import com.landandplot.real_estate.Service.UserService;
import com.landandplot.real_estate.dto.UpdateProfileRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Logged-in user ka profile
    @GetMapping("/profile")
    public ResponseEntity<?> getMyProfile(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first"));
        }

        UserEntity user = userService.getUserByEmail(
                authentication.getName()
        );

        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "name", user.getName() == null ? "" : user.getName(),
                "email", user.getEmail() == null ? "" : user.getEmail(),
                "phone", user.getPhoneNumber() == null ? "" : user.getPhoneNumber(),
                "role", user.getRole() == null ? "USER" : user.getRole()
        ));
    }

    // Logged-in user ka profile update
    @PutMapping("/me")
    public ResponseEntity<?> updateMyProfile(
            Authentication authentication,
            @RequestBody UpdateProfileRequest request) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first"));
        }

        UserEntity user = userService.getUserByEmail(
                authentication.getName()
        );

        UserEntity updatedUser = userService.updateProfile(
                user.getId(), request
        );

        return ResponseEntity.ok(Map.of(
                "message", "Profile updated successfully",
                "id", updatedUser.getId(),
                "name", updatedUser.getName() == null ? "" : updatedUser.getName(),
                "email", updatedUser.getEmail() == null ? "" : updatedUser.getEmail(),
                "phone", updatedUser.getPhoneNumber() == null ? "" : updatedUser.getPhoneNumber(),
                "role", updatedUser.getRole() == null ? "USER" : updatedUser.getRole()
        ));
    }
}