package com.inventory.infrastructure.repositories;

import com.inventory.application.OrderService;
import com.inventory.domain.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryOrderRepository implements OrderService.OrderRepository {

    private final List<Order> orders = Collections.synchronizedList(new ArrayList<>());

    @Override
    public void save(Order order) {
        orders.add(order);
    }

    @Override
    public List<Order> findAll() {
        synchronized (orders) {
            return new ArrayList<>(orders);
        }
    }
}


