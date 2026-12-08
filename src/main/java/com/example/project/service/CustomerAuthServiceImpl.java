package com.example.project.service;

import com.example.project.dto.request.CustomerRegisterRequest;
import com.example.project.exception.APIException;
import com.example.project.model.Role;
import com.example.project.model.RoleType;
import com.example.project.model.User;
import com.example.project.repositories.RoleRepository;
import com.example.project.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerAuthServiceImpl implements CustomerAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailVerificationService emailVerificationService;

    @Override
    @Transactional
    public User registerCustomer(CustomerRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new APIException("Email already exists");
        }

        User customer = new User();

        customer.setUserName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));

        customer.setIsAdmin(false);
        customer.setEmailVerified(false);
        customer.setActive(false);

        Role customerRole = roleRepository.findByRoleName(RoleType.ROLE_CUSTOMER)
                .orElseThrow(() -> new APIException("ROLE_CUSTOMER not found"));

        customer.setRole(customerRole);

        User savedCustomer = userRepository.save(customer);

        emailVerificationService.generateAndSendOtp(savedCustomer);

        return savedCustomer;
    }

    @Override
    @Transactional
    public boolean verifyEmail(String email, String otp) {

        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new APIException("User not found"));

        if (Boolean.TRUE.equals(customer.getEmailVerified())) {
            return true;
        }

        return emailVerificationService.verifyOtp(customer, otp);
    }

    @Override
    @Transactional
    public void resendVerificationOtp(String email) {

        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new APIException("User not found"));

        if (Boolean.TRUE.equals(customer.getEmailVerified())) {
            throw new APIException("Email is already verified");
        }

        emailVerificationService.generateAndSendOtp(customer);
    }
}