package com.example.project.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerRazorpayOrder {

    private Long rmsOrderId;
    private String razorpayOrderId;
    private String keyId;
    private Integer amount;
    private String currency;
}
