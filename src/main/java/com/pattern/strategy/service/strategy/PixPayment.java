package com.pattern.strategy.service.strategy;

import org.springframework.stereotype.Service;

@Service
public class PixPayment implements PaymentGatewayStrategyInterface {

    @Override
    public void processPayment() {
        System.out.println("Processing pix payment");
    }

    @Override
    public Integer paymentType() {
        return 3;
    }

}
