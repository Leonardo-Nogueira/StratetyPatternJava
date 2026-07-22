package com.pattern.strategy.service.strategy;

import org.springframework.stereotype.Service;

@Service
public class CreditCardPayment implements PaymentGatewayStrategyInterface {

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment");
    }

    @Override
    public Integer paymentType() {
        return 1;
    }

}
