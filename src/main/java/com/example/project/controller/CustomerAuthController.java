package com.example.project.controller;

import com.example.project.dto.request.CustomerRegisterRequest;
import com.example.project.model.User;
import com.example.project.service.CustomerAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/rms/customer/auth")
public class CustomerAuthController {

    @Autowired
    private CustomerAuthService customerAuthService;

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@Valid @RequestBody CustomerRegisterRequest request) {

        User customer = customerAuthService.registerCustomer(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                        "id", customer.getId(),
                        "name", customer.getUserName(),
                        "email", customer.getEmail(),
                        "phone", customer.getPhone(),
                        "emailVerified", customer.getEmailVerified(),
                        "active", customer.getActive(),
                        "message", "Registration successful. Please verify your email."
                )
        );
    }

    @PostMapping("/verify-email")
    public ResponseEntity<?> verifyEmail(
            @RequestParam String email,
            @RequestParam String otp) {

        boolean verified = customerAuthService.verifyEmail(email, otp);

        if (!verified) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of("message", "Invalid or expired OTP")
            );
        }

        return ResponseEntity.ok(
                Map.of("message", "Email verified successfully. You can now login.")
        );
    }

    @PostMapping("/resend-verification")
    public ResponseEntity<?> resendVerificationOtp(
            @RequestParam String email) {

        customerAuthService.resendVerificationOtp(email);

        return ResponseEntity.ok(
                Map.of("message", "OTP sent successfully")
        );
    }
}