package org.example.ss10_05.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    public void reduceStock(String orderCode) {
        log.info("InventoryService - Reducing stock for order: {}", orderCode);
        throw new RuntimeException("Inventory Update Failed");
    }
}
