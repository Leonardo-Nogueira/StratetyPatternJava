package com.pattern.strategy.controller.strategy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pattern.strategy.service.strategy.StrategyPatternBonusService;
import com.pattern.strategy.service.strategy.StrategyPatternService;

@RestController
@RequestMapping("/strategy")
public class StrategyPatternController {

    private final StrategyPatternService strategyPatternService;
    private final StrategyPatternBonusService strategyPatternBonusService;

    public StrategyPatternController(StrategyPatternService strategyPatternService,
            StrategyPatternBonusService strategyPatternBonusService) {
        this.strategyPatternService = strategyPatternService;
        this.strategyPatternBonusService = strategyPatternBonusService;
    }

    @GetMapping("/pay/{paymentType}")
    public void processPayment(@PathVariable Integer paymentType) {
        strategyPatternService.processPayment(paymentType);
    }

    @GetMapping("/pay-with-bonus/{paymentType}")
    public void processPaymentWithBonus(@PathVariable Integer paymentType) {
        strategyPatternBonusService.processPaymentBonus(paymentType);
    }

}
