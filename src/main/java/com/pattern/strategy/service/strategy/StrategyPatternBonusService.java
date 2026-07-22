package com.pattern.strategy.service.strategy;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class StrategyPatternBonusService {

    private final Map<Integer, PaymentGatewayStrategyInterface> paymentGateways;

    public StrategyPatternBonusService(List<PaymentGatewayStrategyInterface> paymentGateways) {
        this.paymentGateways = paymentGateways.stream()
                .collect(Collectors.toMap(PaymentGatewayStrategyInterface::paymentType, Function.identity()));
    }

    public void processPaymentBonus(Integer paymentType) {

        var paymentGatewayStrategyInterface = paymentGateways.get(paymentType);

        if (paymentGatewayStrategyInterface == null) {
            throw new IllegalArgumentException("Invalid payment type");
        }

        paymentGatewayStrategyInterface.processPayment();

    }

}
