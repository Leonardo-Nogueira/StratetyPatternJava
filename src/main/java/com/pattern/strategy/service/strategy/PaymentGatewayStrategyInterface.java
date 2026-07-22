package com.pattern.strategy.service.strategy;

public interface PaymentGatewayStrategyInterface {
    void processPayment();

    Integer paymentType();
}
