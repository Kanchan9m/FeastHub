package com.example.project.service;

import com.example.project.dto.request.CustomerPaymentVerification;
import com.example.project.dto.response.CustomerRazorpayOrder;

public interface CustomerOrderPayment {

    CustomerRazorpayOrder createPaymentOrder(Long orderId, String customerEmail);

    void verifyPayment(CustomerPaymentVerification request, String customerEmail);
}
