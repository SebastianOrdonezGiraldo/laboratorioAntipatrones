package com.inventory.infrastructure.repositories;

import com.inventory.application.InventoryService;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryInventoryRepository implements InventoryService.InventoryRepository {

    private final ConcurrentHashMap<String, Integer> productIdToQuantity = new ConcurrentHashMap<>();

    @Override
    public int getQuantity(String productId) {
        Integer qty = productIdToQuantity.get(productId);
        return qty == null ? 0 : qty;
    }

    @Override
    public void setQuantity(String productId, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must be >= 0");
        }
        productIdToQuantity.put(productId, quantity);
    }

    @Override
    public Map<String, Integer> findAll() {
        return Collections.unmodifiableMap(productIdToQuantity);
    }

    @Override
    public void removeProduct(String productId) {
        productIdToQuantity.remove(productId);
    }
}


