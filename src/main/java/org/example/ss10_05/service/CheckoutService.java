package org.example.ss10_05.service;

import org.example.ss10_05.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public CheckoutService(OrderService orderService,
                           PaymentService paymentService,
                           InventoryService inventoryService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public Order checkout(String orderCode, Double amount) {
        Order order = orderService.createOrder(orderCode, amount);
        paymentService.processPayment(orderCode, amount);
        inventoryService.reduceStock(orderCode);
        order.setStatus("SUCCESS");
        return order;
    }
}
