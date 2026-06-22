package com.diego.ecommerce.repository;

import com.diego.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_EmailOrderByFechaDesc(String email);
}
