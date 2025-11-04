package com.inventory.infrastructure.email;

public interface EmailGateway {
    void sendOrderConfirmation(String email, String orderDetails);
}


