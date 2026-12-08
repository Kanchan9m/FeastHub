package com.example.project.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderResponse {

    private Long orderId;
    private Long restaurantId;
    private String restaurantName;

    private String customerName;
    private String phoneNumber;
    private String deliveryAddress;
    private String city;
    private String state;
    private String pincode;

    private BigDecimal subtotal;
    private BigDecimal deliveryFee;
    private BigDecimal tax;
    private BigDecimal totalAmount;

    private String orderStatus;
    private String paymentStatus;
    private String paymentMethod;

    private LocalDateTime createdAt;

    private List<OrderItemResponse> items;
}
