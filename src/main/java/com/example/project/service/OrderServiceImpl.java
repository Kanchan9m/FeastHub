package com.example.project.service;

import com.example.project.dto.request.OrderItemRequest;
import com.example.project.dto.request.OrderRequest;
import com.example.project.dto.response.OrderItemResponse;
import com.example.project.dto.response.OrderResponse;
import com.example.project.model.*;
import com.example.project.repositories.MenuItemRepository;
import com.example.project.repositories.OrderRepository;
import com.example.project.repositories.UserRepository;

import com.example.project.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private MenuItemRepository menuItemRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Customer is not authenticated");
        }

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        String email = userDetails.getEmail();
        User customer = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Customer not found"));

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("Cart cannot be empty");
        }

        if (request.getFullName() == null || request.getFullName().isBlank() || request.getPhoneNumber() == null
                || request.getDeliveryAddress() == null || request.getCity() == null
                || request.getState() == null || request.getPincode() == null) {
            throw new RuntimeException("All delivery details are required");
        }

        for (OrderItemRequest itemRequest : request.getItems()) {
            if (itemRequest.getMenuItemId() == null || itemRequest.getQuantity() == null || itemRequest.getQuantity() <= 0) {
                throw new RuntimeException("Invalid cart item or quantity");
            }
        }

        // 4. Fetch menu items from database
        List<Long> menuItemIds = request.getItems().stream()
                .map(OrderItemRequest::getMenuItemId).toList();

        if (new HashSet<>(menuItemIds).size() != menuItemIds.size()) {
            throw new RuntimeException("Duplicate menu items are not allowed");
        }

        List<MenuItem> menuItems = menuItemRepository.findAllById(menuItemIds);

        if (menuItems.size() != menuItemIds.size()) {
            throw new RuntimeException("One or more menu items do not exist");
        }

        // 5. Validate menu item availability and restaurant
        Restaurants restaurant = menuItems.get(0).getRestaurant();

        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found for menu item");
        }

        if (!Boolean.TRUE.equals(restaurant.getApproved())) {
            throw new RuntimeException("Restaurant is not approved");
        }

        for (MenuItem menuItem : menuItems) {

            if (!Boolean.TRUE.equals(menuItem.getAvailable())) {
                throw new RuntimeException(menuItem.getMenuName() + " is currently unavailable");
            }

            if (menuItem.getRestaurant() == null || !Objects.equals(
                    menuItem.getRestaurant().getId(), restaurant.getId())) {
                throw new RuntimeException("All cart items must belong to the same restaurant");
            }
        }

        // 6. Create order
        Order order = new Order();

        order.setCustomer(customer);
        order.setRestaurant(restaurant);

        order.setCustomerName(request.getFullName());
        order.setPhoneNumber(request.getPhoneNumber());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setCity(request.getCity());
        order.setState(request.getState());
        order.setPincode(request.getPincode());

        order.setPaymentMethod(PaymentMethod.COD);
        order.setPaymentStatus(PaymentStatus.PENDING);
        order.setOrderStatus(OrderStatus.CONFIRMED);

        // 7. Calculate subtotal and create order items
        BigDecimal subtotal = BigDecimal.ZERO;

        Map<Long, Integer> quantityMap = new HashMap<>();

        for (OrderItemRequest itemRequest : request.getItems()) {
            quantityMap.put(itemRequest.getMenuItemId(), itemRequest.getQuantity());
        }

        for (MenuItem menuItem : menuItems) {

            Integer quantity = quantityMap.get(menuItem.getId());

            BigDecimal price = menuItem.getPrice();

            BigDecimal itemTotal = price.multiply(BigDecimal.valueOf(quantity));

            subtotal = subtotal.add(itemTotal);

            OrderItem orderItem = new OrderItem();

            orderItem.setMenuItem(menuItem);
            orderItem.setMenuName(menuItem.getMenuName());
            orderItem.setPrice(price);
            orderItem.setQuantity(quantity);
            orderItem.setTotalPrice(itemTotal);

            order.addItem(orderItem);
        }

        // 8. Calculate delivery fee
        BigDecimal deliveryFee = subtotal.compareTo(
                new BigDecimal("499")) >= 0 ? BigDecimal.ZERO : new BigDecimal("30.00");

        // 9. Calculate tax (5%)
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);

        // 10. Calculate final total
        BigDecimal totalAmount = subtotal.add(deliveryFee).add(tax);

        order.setSubtotal(subtotal);
        order.setDeliveryFee(deliveryFee);
        order.setTax(tax);
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getMyOrders() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        String email = userDetails.getEmail();

        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Order> orders = orderRepository.findByCustomerOrderByCreatedAtDesc(customer);

        return orders.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private OrderResponse mapToResponse(Order order) {

        OrderResponse response = new OrderResponse();

        response.setOrderId(order.getId());
        response.setRestaurantId(order.getRestaurant().getId());
        response.setRestaurantName(order.getRestaurant().getRestaurantName());

        response.setCustomerName(order.getCustomerName());
        response.setPhoneNumber(order.getPhoneNumber());
        response.setDeliveryAddress(order.getDeliveryAddress());
        response.setCity(order.getCity());
        response.setState(order.getState());
        response.setPincode(order.getPincode());

        response.setSubtotal(order.getSubtotal());
        response.setDeliveryFee(order.getDeliveryFee());
        response.setTax(order.getTax());
        response.setTotalAmount(order.getTotalAmount());

        response.setOrderStatus(order.getOrderStatus().name());
        response.setPaymentStatus(order.getPaymentStatus().name());
        response.setPaymentMethod(order.getPaymentMethod().name());

        response.setCreatedAt(order.getCreatedAt());

        List<OrderItemResponse> itemResponses = order.getItems().stream().map(item -> {
                    OrderItemResponse itemResponse = new OrderItemResponse();

                    itemResponse.setMenuItemId(item.getMenuItem().getId());
                    itemResponse.setMenuName(item.getMenuName());
                    itemResponse.setPrice(item.getPrice());
                    itemResponse.setQuantity(item.getQuantity());
                    itemResponse.setTotalPrice(item.getTotalPrice());
                    return itemResponse;
                }).toList();

        response.setItems(itemResponses);

        return response;
    }

}