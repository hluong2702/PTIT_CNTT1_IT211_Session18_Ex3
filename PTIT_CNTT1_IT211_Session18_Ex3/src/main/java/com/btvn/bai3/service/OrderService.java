package com.btvn.bai3.service;

import com.btvn.bai3.dto.OrderItemRequest;
import com.btvn.bai3.entity.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(List<OrderItemRequest> items, String email);
    List<Order> getMyOrders(String email);
    List<Order> getAllOrders();
    Order updateStatus(Long id, String status);
}
