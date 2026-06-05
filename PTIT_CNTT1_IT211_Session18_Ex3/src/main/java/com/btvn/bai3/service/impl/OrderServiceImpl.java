package com.btvn.bai3.service.impl;

import com.btvn.bai3.dto.OrderItemRequest;
import com.btvn.bai3.entity.Order;
import com.btvn.bai3.entity.OrderItem;
import com.btvn.bai3.entity.Product;
import com.btvn.bai3.entity.User;
import com.btvn.bai3.repository.OrderItemRepository;
import com.btvn.bai3.repository.OrderRepository;
import com.btvn.bai3.repository.ProductRepository;
import com.btvn.bai3.repository.UserRepository;
import com.btvn.bai3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public Order createOrder(List<OrderItemRequest> items, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(new Date());
        order.setStatus("PENDING");

        double totalMoney = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemDto : items) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPriceBuy(product.getPrice());

            totalMoney += product.getPrice() * itemDto.getQuantity();
            orderItems.add(orderItem);
        }

        order.setTotalMoney(totalMoney);
        Order savedOrder = orderRepository.save(order);
        orderItemRepository.saveAll(orderItems);

        return savedOrder;
    }

    @Override
    public List<Order> getMyOrders(String email) {
        return orderRepository.findByUserEmailOrderByCreatedDateDesc(email);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
