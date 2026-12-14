package com.landandplot.real_estate.Service;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    private final SecureRandom random = new SecureRandom();

    private final ConcurrentHashMap<String, OtpData> otpStorage =
            new ConcurrentHashMap<>();

    private static class OtpData {
        String otp;
        LocalDateTime expiryTime;
        int attempts;

        OtpData(String otp) {
            this.otp = otp;
            this.expiryTime = LocalDateTime.now().plusMinutes(5);
            this.attempts = 0;
        }
    }

    // Generate and send OTP
    public void sendOtp(String phoneNumber) {

        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number is required");
        }

        String otp = String.format("%06d", random.nextInt(1000000));

        otpStorage.put(phoneNumber.trim(), new OtpData(otp));

        // Development mode only
        System.out.println("OTP for " + phoneNumber + " : " + otp);

    }

    // Verify OTP
    public boolean verifyOtp(String phoneNumber, String enteredOtp) {

        if (phoneNumber == null || enteredOtp == null) {
            return false;
        }

        OtpData data = otpStorage.get(phoneNumber.trim());

        if (data == null) {
            return false;
        }

        if (LocalDateTime.now().isAfter(data.expiryTime)) {
            otpStorage.remove(phoneNumber.trim());
            return false;
        }

        if (data.attempts >= 3) {
            otpStorage.remove(phoneNumber.trim());
            return false;
        }

        data.attempts++;

        if (data.otp.equals(enteredOtp)) {
            otpStorage.remove(phoneNumber.trim());
            return true;
        }

        return false;
    }
}