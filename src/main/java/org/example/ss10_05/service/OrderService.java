package org.example.ss10_05.service;

import org.example.ss10_05.entity.Order;
import org.example.ss10_05.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String orderCode, Double amount) {
        Order order = new Order();
        order.setOrderCode(orderCode);
        order.setTotalAmount(amount);
        order.setStatus("PENDING");

        Order savedOrder = orderRepository.save(order);
        log.info("OrderService - Order created with code: {} - Status: PENDING", orderCode);
        return savedOrder;
    }
}
