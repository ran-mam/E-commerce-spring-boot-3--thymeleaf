package com.backend.mam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.mam.model.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

	List<Order> findByUserId(Integer userId);

	Order findByOrderId(String orderId);

}
