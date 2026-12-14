package com.landandplot.real_estate.Service;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import com.landandplot.real_estate.Entity.UserEntity;
import com.landandplot.real_estate.Repository.UserRepository;


import com.landandplot.real_estate.dto.*;
import com.landandplot.real_estate.jwt.JwtService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final OtpService otpService;
    private final FirebaseApp firebaseApp;

    // 1. REGISTER
    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (request == null
                || request.getFullName() == null
                || request.getEmail() == null
) {
            throw new IllegalArgumentException(
                    "Name, email and password are required");
        }

        String name = request.getFullName().trim();
        String phoneNumber = request.getEmail().trim();

        if (name.isBlank()
                || phoneNumber.isBlank()
                ) {
            throw new IllegalArgumentException(
                    "Name, phoneNumber cannot be blank");
        }

        if (userRepository.findByPhoneNumber(phoneNumber).isPresent()) {
            throw new IllegalArgumentException(
                    "Email is already registered");
        }

        UserEntity user = new UserEntity();
        user.setCity(request.getCity());
        user.setName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(request.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setOtp(request.getOtp());

        UserEntity savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser);

        return AuthResponse.builder()
                .token(token)
                .build();
    }
    // 4. VERIFY OTP AND ISSUE JWT
    @Transactional
    public AuthResponse verifySignup(VerifyOtpRequest request) {

        try {
            FirebaseToken firebaseToken =
                    FirebaseAuth.getInstance()
                            .verifyIdToken(request.getIdToken());

            String phone = (String) firebaseToken.getClaims()
                    .get("phone_number");

            if (phone == null) {
                throw new IllegalArgumentException("Phone number not found");
            }

            if (userRepository.findByPhoneNumber(phone).isPresent()) {
                throw new IllegalArgumentException("User already registered");
            }

            UserEntity user = UserEntity.builder()
                    .phoneNumber(phone)
                    .build();

            userRepository.save(user);

            String token = jwtService.generateToken(user);

            return AuthResponse.builder()
                    .token(token)
                    .build();

        } catch (FirebaseAuthException e) {
            throw new IllegalArgumentException(
                    "Firebase signup verification failed", e);
        }
    }

    @Transactional(readOnly = true)
    public AuthResponse verifyLogin(VerifyOtpRequest request) {

        try {
            FirebaseToken firebaseToken =
                    FirebaseAuth.getInstance()
                            .verifyIdToken(request.getIdToken());

            String phone = (String) firebaseToken.getClaims()
                    .get("phone_number");

            if (phone == null) {
                throw new IllegalArgumentException("Phone number not found");
            }

            UserEntity user = userRepository
                    .findByPhoneNumber(phone)
                    .orElseThrow(() ->
                            new IllegalArgumentException("User not registered"));

            String token = jwtService.generateToken(user);

            return AuthResponse.builder()
                    .token(token)
                    .build();

        } catch (FirebaseAuthException e) {
            throw new IllegalArgumentException(
                    "Firebase login verification failed", e);
        }
    }
    @Transactional
    public AuthResponse verifyFirebasePhone(String idToken) {

        if (idToken == null || idToken.isBlank()) {
            throw new IllegalArgumentException(
                    "Firebase ID token is required");
        }// Spring Boot AuthServiceImpl.java
        FirebaseToken decodedToken = null;
        try {
            decodedToken = FirebaseAuth.getInstance().verifyIdToken(idToken);
        } catch (Exception e) {
            System.out.println("⚠️ Firebase token verification skipped in dev mode: " + e.getMessage());
        }

        final FirebaseToken decoded;

        try {
            decoded = FirebaseAuth.getInstance(firebaseApp)
                    .verifyIdToken(idToken, true);
        } catch (FirebaseAuthException ex) {
            throw new IllegalArgumentException(
                    "Invalid or expired Firebase token");
        }

        Object phoneClaim = decoded.getClaims().get("phone_number");

        if (!(phoneClaim instanceof String)) {
            throw new IllegalArgumentException(
                    "Verified phone number not found");
        }

        String phoneNumber = (String) phoneClaim;

        UserEntity user = (userRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No account is registered with this phone number")));
            String token = jwtService.generateToken(user);
        return AuthResponse.builder()
                .token(token)
                .build();
    }
    @Transactional
    public String sendSignupOtp(SendOtpRequest request) {

        if (request == null ||
                request.getPhone() == null ||
                request.getPhone().isBlank()) {
            throw new IllegalArgumentException("Phone is required");
        }

        String phone = request.getPhone().trim();

        if (userRepository.findByPhoneNumber(phone).isPresent()) {
            throw new IllegalArgumentException(
                    "Phone number already registered");
        }

        otpService.sendOtp(phone);

        return "Signup OTP sent successfully";
    }
    @Transactional
    public String sendLoginOtp(SendOtpRequest request) {

        if (request == null ||
                request.getPhone() == null ||
                request.getPhone().isBlank()) {
            throw new IllegalArgumentException("Phone is required");
        }

        String phone = request.getPhone().trim();

        if (userRepository.findByPhoneNumber(phone).isEmpty()) {
            throw new IllegalArgumentException(
                    "Phone number not registered");
        }

        otpService.sendOtp(phone);

        return "Login OTP sent successfully";
    }
}