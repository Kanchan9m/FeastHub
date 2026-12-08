package com.example.project.controller;

import com.example.project.dto.request.CustomerPaymentVerification;
import com.example.project.dto.request.OrderRequest;
import com.example.project.dto.response.CustomerRazorpayOrder;
import com.example.project.dto.response.OrderResponse;
import com.example.project.security.UserDetailsImpl;
import com.example.project.service.CustomerOrderPayment;
import com.example.project.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rms/customer/auth")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CustomerOrderPayment customerOrderPayment;

    @PostMapping("/orders")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {

        OrderResponse response = orderService.placeOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/orders/{orderId}/payment")
    public ResponseEntity<CustomerRazorpayOrder> createPaymentOrder(@PathVariable Long orderId, Authentication authentication) {

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        CustomerRazorpayOrder response = customerOrderPayment.createPaymentOrder(orderId, userDetails.getEmail());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getMyOrders() {
        return ResponseEntity.ok(orderService.getMyOrders());
    }

    @PostMapping("/orders/payment/verify")
    public ResponseEntity<String> verifyPayments(@RequestBody CustomerPaymentVerification request,
            Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        customerOrderPayment.verifyPayment(request, userDetails.getEmail());

        return ResponseEntity.ok("Payment verified successfully");
    }
}