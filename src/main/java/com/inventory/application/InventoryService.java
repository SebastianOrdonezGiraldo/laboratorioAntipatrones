package com.inventory.application;

import com.inventory.domain.exceptions.StockException;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

public class InventoryService {

    public interface InventoryRepository {
        int getQuantity(String productId);
        void setQuantity(String productId, int quantity);
        Map<String, Integer> findAll();
        void removeProduct(String productId);
    }

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository");
    }

    public void addProduct(String productId, int quantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be > 0");
        }
        int current = repository.getQuantity(productId);
        long newQuantity = (long) current + (long) quantity;
        if (newQuantity > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("quantity overflow for product " + productId);
        }
        repository.setQuantity(productId, (int) newQuantity);
    }

    public void decreaseStock(String productId, int quantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be > 0");
        }
        int current = repository.getQuantity(productId);
        if (current < quantity) {
            throw new StockException("Not enough stock for product " + productId);
        }
        repository.setQuantity(productId, current - quantity);
    }

    public void removeProductCompletely(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank");
        }
        repository.removeProduct(productId);
    }

    public int getAvailableQuantity(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank");
        }
        return repository.getQuantity(productId);
    }

    public int totalUnitsInStock() {
        return repository.findAll().values().stream().mapToInt(Integer::intValue).sum();
    }

    public Map<String, Integer> snapshot() {
        return Collections.unmodifiableMap(repository.findAll());
    }
}


