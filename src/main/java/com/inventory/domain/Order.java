package com.inventory.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Order {
    private final String id;
    private final String email;
    private final List<OrderLine> lines;
    private OrderStatus status;

    public Order(String email, List<OrderLine> lines) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email must not be blank");
        }
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("lines must not be empty");
        }
        this.id = UUID.randomUUID().toString();
        this.email = email;
        this.lines = new ArrayList<>(lines);
        this.status = OrderStatus.CREATED;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void confirm() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Order cannot be confirmed from status: " + status);
        }
        status = OrderStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Confirmed order cannot be cancelled");
        }
        status = OrderStatus.CANCELLED;
    }

    public int totalQuantity() {
        return lines.stream().mapToInt(OrderLine::getQuantity).sum();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order order = (Order) o;
        return id.equals(order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


