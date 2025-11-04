package com.inventory.interfaces.cli;

import com.inventory.application.InventoryService;
import com.inventory.application.OrderService;
import com.inventory.domain.Order;
import com.inventory.domain.OrderLine;
import com.inventory.infrastructure.email.ConsoleEmailGateway;
import com.inventory.infrastructure.email.EmailGateway;
import com.inventory.infrastructure.repositories.InMemoryInventoryRepository;
import com.inventory.infrastructure.repositories.InMemoryOrderRepository;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        InMemoryInventoryRepository inventoryRepository = new InMemoryInventoryRepository();
        InventoryService inventoryService = new InventoryService(inventoryRepository);

        InMemoryOrderRepository orderRepository = new InMemoryOrderRepository();
        EmailGateway emailGateway = new ConsoleEmailGateway();
        OrderService orderService = new OrderService(inventoryService, orderRepository, emailGateway);

        inventoryService.addProduct("P1", 10);
        inventoryService.addProduct("P2", 5);

        System.out.println("Initial inventory:");
        printInventory(inventoryService.snapshot());

        List<OrderLine> lines = List.of(
                new OrderLine("P1", 3),
                new OrderLine("P2", 2)
        );
        Order order = orderService.createOrder("user@example.com", lines);
        System.out.println("Created order: " + order.getId() + " (status: " + order.getStatus() + ")");

        System.out.println("\nInventory after order:");
        printInventory(inventoryService.snapshot());
    }

    private static void printInventory(Map<String, Integer> snapshot) {
        System.out.println("Total units: " + snapshot.values().stream().mapToInt(Integer::intValue).sum());
        snapshot.forEach((id, qty) -> System.out.println("Product ID: " + id + ", Quantity: " + qty));
    }
}


