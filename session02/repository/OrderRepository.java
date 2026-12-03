package com.example.session02.repository;

import com.example.session02.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {

    public List<Order> findAll() {
        return new ArrayList<>();
    }

    public Order findById(Long id) {
        return null;
    }

    public void save(Order order) {
        // Lưu đơn hàng
    }
}