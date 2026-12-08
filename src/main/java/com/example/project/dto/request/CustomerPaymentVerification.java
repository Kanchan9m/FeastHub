package com.example.project.dto.request;

import lombok.Data;

@Data
public class CustomerPaymentVerification {

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;
}
