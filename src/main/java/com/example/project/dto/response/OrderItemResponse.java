package com.example.project.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponse {

    private Long menuItemId;
    private String menuName;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal totalPrice;
}
