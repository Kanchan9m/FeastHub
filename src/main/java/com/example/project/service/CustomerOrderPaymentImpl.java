package com.example.project.service;

import com.example.project.dto.request.CustomerPaymentVerification;
import com.example.project.dto.response.CustomerRazorpayOrder;
import com.example.project.exception.APIException;
import com.example.project.model.*;
import com.example.project.repositories.OrderRepository;
import com.example.project.repositories.UserRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import jakarta.transaction.Transactional;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Service
public class CustomerOrderPaymentImpl implements CustomerOrderPayment{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RazorpayClient razorpayClient;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    

    @Override
    @Transactional
    public CustomerRazorpayOrder createPaymentOrder(Long orderId, String customerEmail) {

        // 1. Fetch authenticated customer
        var customer = userRepository.findByEmail(customerEmail)
                .orElseThrow(() -> new APIException("Customer not found"));

        // 2. Fetch order belonging to this customer
        Order order = orderRepository.findByIdAndCustomer(orderId, customer)
                .orElseThrow(() -> new APIException("Order not found"));

        // 3. Prevent payment for already-paid orders
        if (order.getPaymentStatus() == PaymentStatus.PAID) {
            throw new APIException("Order has already been paid");
        }

        // 4. Prevent creating another Razorpay order
        //    for an order that already has one.
        if (order.getRazorpayOrderId() != null && !order.getRazorpayOrderId().isBlank()) {

            throw new APIException("A Razorpay payment order already exists for this order");
        }

        // 5. Validate amount
        BigDecimal totalAmount = order.getTotalAmount();

        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new APIException("Invalid order amount");
        }

        // Convert INR to paise
        int amountInPaise = totalAmount.multiply(new BigDecimal("100")).setScale(0, RoundingMode.UNNECESSARY).intValueExact();

        try {

            // 6. Create Razorpay order request
            JSONObject razorpayRequest = new JSONObject();

            razorpayRequest.put("amount", amountInPaise);
            razorpayRequest.put("currency", "INR");
            razorpayRequest.put("receipt", "RMS_ORDER_" + order.getId());

            JSONObject notes = new JSONObject();
            notes.put("rms_order_id", order.getId());
            notes.put("customer_email", customerEmail);

            razorpayRequest.put("notes", notes);

            // 7. Create Razorpay order
            com.razorpay.Order razorpayOrder = razorpayClient.orders.create(razorpayRequest);

            String razorpayOrderId = razorpayOrder.get("id");

            // 8. Save Razorpay details in RMS order
            order.setRazorpayOrderId(razorpayOrderId);
            order.setPaymentMethod(PaymentMethod.RAZORPAY);
            orderRepository.save(order);

            // 9. Return checkout details
            return new CustomerRazorpayOrder(order.getId(), razorpayOrderId, razorpayKeyId, amountInPaise, "INR");

        } catch (RazorpayException e) {
            throw new APIException("Unable to create Razorpay order: " + e.getMessage());
        }
    }
    @Override
    @Transactional
    public void verifyPayment(CustomerPaymentVerification request, String customerEmail) {
        User customer = userRepository.findByEmail(customerEmail)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

//        Order order = orderRepository.findByIdAndCustomer(orderIdFromRazorpay(request), customer)
//                .orElseThrow(() -> new RuntimeException("Order not found"));

        Order order = orderRepository.findByRazorpayOrderId(request.getRazorpayOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getCustomer().getId().equals(customer.getId())) {
            throw new RuntimeException("Unauthorized order access");
        }

        if (order.getPaymentStatus() == PaymentStatus.PAID) {
            throw new RuntimeException("Order is already paid");
        }

        if (order.getRazorpayOrderId() == null ||
                !order.getRazorpayOrderId().equals(request.getRazorpayOrderId())) {
            throw new RuntimeException("Razorpay order ID mismatch");
        }

        String generatedSignature = generateSignature(
                request.getRazorpayOrderId() + "|" + request.getRazorpayPaymentId()
        );

        if (!MessageDigest.isEqual(
                generatedSignature.getBytes(StandardCharsets.UTF_8),
                request.getRazorpaySignature().getBytes(StandardCharsets.UTF_8)
        )) {
            throw new RuntimeException("Invalid Razorpay signature");
        }

        order.setRazorpayPaymentId(request.getRazorpayPaymentId());
        order.setPaymentStatus(PaymentStatus.PAID);
        order.setStatus(OrderStatus.CONFIRMED);

        orderRepository.save(order);
    }
    private String generateSignature(String payload) {
        try {
            String secret = razorpayKeySecret;

            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec secretKeySpec = new SecretKeySpec(
                    secret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(secretKeySpec);

            byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));

            return bytesToHex(hash);

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate Razorpay signature", e);
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();

        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }

        return result.toString();
    }
}
