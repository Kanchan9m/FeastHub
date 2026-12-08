package com.example.project.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequest {

    private String fullName;
    private String phoneNumber;

    private String deliveryAddress;
    private String city;
    private String state;
    private String pincode;

    private String paymentMethod;

    private List<OrderItemRequest> items;
}
