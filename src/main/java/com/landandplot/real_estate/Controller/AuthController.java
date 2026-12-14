package com.landandplot.real_estate.Controller;

import com.landandplot.real_estate.Entity.UserEntity;
import com.landandplot.real_estate.Service.AuthService;
import com.landandplot.real_estate.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register new user
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request) {

        try {
            AuthResponse user = authService.register(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Registration successful. User ID: "
                            + user.getUser());

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }


    @PostMapping("/signup/send-otp")
    public ResponseEntity<?> sendSignupOtp(
            @RequestBody SendOtpRequest request) {

        return ResponseEntity.ok(
                authService.sendSignupOtp(request)
        );
    }

    @PostMapping("/login/send-otp")
    public ResponseEntity<?> sendLoginOtp(
            @RequestBody SendOtpRequest request) {

        return ResponseEntity.ok(
                authService.sendLoginOtp(request)
        );
    }

    // Verify OTP endpoint
    @PostMapping("/signup/verify-otp")
    public ResponseEntity<?> verifySignup(
           @RequestBody VerifySignupRequest request
           ) {

        return ResponseEntity.ok(
                authService.verifySignup(request.getVerifyOtpRequest())
        );
    }

    @PostMapping("/login/verify-otp")
    public ResponseEntity<?> verifyLogin(
            @RequestBody VerifyOtpRequest request) {

        return ResponseEntity.ok(
                authService.verifyLogin(request)
        );
    }
    @PostMapping("/phone/verify")
    public ResponseEntity<?> verifyFirebasePhone(
            @RequestBody FirebasePhoneVerifyRequest request) {

        AuthResponse response =
                authService.verifyFirebasePhone(request.getIdToken());

        return ResponseEntity.ok(response);
    }
}