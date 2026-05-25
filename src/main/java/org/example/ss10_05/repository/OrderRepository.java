package org.example.ss10_05.repository;

import org.example.ss10_05.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
