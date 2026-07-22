package com.pattern.strategy.service.strategy;

import org.springframework.stereotype.Service;

@Service
public class CashPayment implements PaymentGatewayStrategyInterface {

    @Override
    public void processPayment() {
        System.out.println("Processing cash payment");
    }

    @Override
    public Integer paymentType() {
        return 2;
    }

}
