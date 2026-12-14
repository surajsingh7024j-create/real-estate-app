package com.landandplot.real_estate.dto;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    private String fullName;
    private String phoneNumber;
    private String email;
    private String city;
    private String role;
    private String otp;
}
