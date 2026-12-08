package com.example.project.repositories;

import com.example.project.model.Order;
import com.example.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerOrderByCreatedAtDesc(User customer);

    Optional<Order> findByIdAndCustomer(Long id, User customer);

    Optional<Order> findByRazorpayOrderId(String razorpayOrderId);
}
