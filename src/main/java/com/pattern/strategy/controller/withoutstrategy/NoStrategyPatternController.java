package com.pattern.strategy.controller.withoutstrategy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pattern.strategy.service.withoutstrategy.NoStrategyPatternService;

@RestController
@RequestMapping("/no-strategy")
public class NoStrategyPatternController {

    private final NoStrategyPatternService noStrategyPatternService;

    public NoStrategyPatternController(NoStrategyPatternService noStrategyPatternService) {
        this.noStrategyPatternService = noStrategyPatternService;
    }

    @GetMapping("/pay/{paymentType}")
    public void processPayment(@PathVariable Integer paymentType) {
        noStrategyPatternService.processPayment(paymentType);
    }

}
