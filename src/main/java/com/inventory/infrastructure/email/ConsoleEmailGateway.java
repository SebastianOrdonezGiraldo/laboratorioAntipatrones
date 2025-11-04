package com.inventory.infrastructure.email;

public class ConsoleEmailGateway implements EmailGateway {
    @Override
    public void sendOrderConfirmation(String email, String orderDetails) {
        System.out.println("Sending order confirmation to " + email);
        System.out.println("Order details:\n" + orderDetails);
    }
}


