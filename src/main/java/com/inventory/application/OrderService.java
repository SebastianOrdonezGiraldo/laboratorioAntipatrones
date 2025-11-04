package com.inventory.application;

import com.inventory.domain.Order;
import com.inventory.domain.OrderLine;
import com.inventory.domain.exceptions.StockException;
import com.inventory.infrastructure.email.EmailGateway;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderService {

    public interface OrderRepository {
        void save(Order order);
        List<Order> findAll();
    }

    private final InventoryService inventoryService;
    private final OrderRepository orderRepository;
    private final EmailGateway emailGateway;

    public OrderService(InventoryService inventoryService,
                        OrderRepository orderRepository,
                        EmailGateway emailGateway) {
        this.inventoryService = Objects.requireNonNull(inventoryService, "inventoryService");
        this.orderRepository = Objects.requireNonNull(orderRepository, "orderRepository");
        this.emailGateway = Objects.requireNonNull(emailGateway, "emailGateway");
    }

    public Order createOrder(String email, List<OrderLine> lines) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email must not be blank");
        }
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("lines must not be empty");
        }

        List<OrderLine> validatedLines = new ArrayList<>(lines);

        for (OrderLine line : validatedLines) {
            int available = inventoryService.getAvailableQuantity(line.getProductId());
            if (available < line.getQuantity()) {
                throw new StockException("Not enough stock for product " + line.getProductId());
            }
        }

        for (OrderLine line : validatedLines) {
            inventoryService.decreaseStock(line.getProductId(), line.getQuantity());
        }

        Order order = new Order(email, validatedLines);
        order.confirm();
        orderRepository.save(order);

        String details = buildOrderDetails(order);
        emailGateway.sendOrderConfirmation(email, details);

        return order;
    }

    public List<Order> listOrders() {
        return orderRepository.findAll();
    }

    private String buildOrderDetails(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(order.getId()).append('\n');
        sb.append("Email: ").append(order.getEmail()).append('\n');
        sb.append("Status: ").append(order.getStatus()).append('\n');
        sb.append("Lines:\n");
        for (OrderLine line : order.getLines()) {
            sb.append(" - ")
              .append(line.getProductId())
              .append(": ")
              .append(line.getQuantity())
              .append('\n');
        }
        return sb.toString();
    }
}


