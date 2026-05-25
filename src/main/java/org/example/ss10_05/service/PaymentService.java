package org.example.ss10_05.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(String orderCode, Double amount) {
        log.info("PaymentService - Processing payment for order: {} - Amount: {}", orderCode, amount);
        log.info("PaymentService - Payment completed successfully for order: {}", orderCode);
    }
}
