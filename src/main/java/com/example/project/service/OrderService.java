package com.example.project.service;

import com.example.project.dto.request.CustomerPaymentVerification;
import com.example.project.dto.request.OrderRequest;
import com.example.project.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(OrderRequest request);

    List<OrderResponse> getMyOrders();

}
