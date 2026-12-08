package com.example.project.service;

import com.example.project.dto.request.CustomerRegisterRequest;
import com.example.project.model.User;

public interface CustomerAuthService {

    User registerCustomer(CustomerRegisterRequest request);

    boolean verifyEmail(String email, String otp);

    void resendVerificationOtp(String email);
}