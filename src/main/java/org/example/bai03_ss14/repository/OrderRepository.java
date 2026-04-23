package org.example.bai03_ss14.repository;

import org.example.bai03_ss14.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}