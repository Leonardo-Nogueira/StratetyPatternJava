package com.pattern.strategy.service.withoutstrategy;

import org.springframework.stereotype.Service;

@Service
public class NoStrategyPatternService {

    public void processPayment(Integer paymentType) {

        if (paymentType == 1) {
            System.out.println("Processing credit card payment");
        } else if (paymentType == 2) {
            System.out.println("Processing debit card payment");
        } else if (paymentType == 3) {
            System.out.println("Processing paypal payment");
        } else {
            System.out.println("Invalid payment method");
        }

    }

}
