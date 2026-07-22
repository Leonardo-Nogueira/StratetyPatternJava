package com.pattern.strategy.service.strategy;

import org.springframework.stereotype.Service;

@Service
public class StrategyPatternService {

    public void processPayment(Integer paymentType) {

        var paymentStrategyType = switch (paymentType) {
            case 1 -> new CreditCardPayment();
            case 2 -> new CashPayment();
            case 3 -> new PixPayment();
            default -> throw new IllegalArgumentException("Invalid payment type");
        };

        paymentStrategyType.processPayment();

    }

}
