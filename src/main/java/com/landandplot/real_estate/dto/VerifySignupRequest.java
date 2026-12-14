package com.landandplot.real_estate.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VerifySignupRequest {
    private VerifyOtpRequest verifyOtpRequest;
    private RegisterRequest registerRequest;
}
