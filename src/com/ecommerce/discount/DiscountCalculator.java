package com.ecommerce.discount;

import com.ecommerce.discount.model.Order;

public class DiscountCalculator {
    private DiscountStrategy discountStrategy;

    public DiscountCalculator(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public double calculateFinalPrice(Order order) {
        if (discountStrategy.isEligible(order)) {
            double discountedPrice = discountStrategy.applyDiscount(order.getTotalAmount());
            System.out.println("✓ Discount applied: " + discountStrategy.getStrategyDescription());
            return discountedPrice;
        } else {
            System.out.println("✗ Not eligible for: " + discountStrategy.getStrategyDescription());
            return order.getTotalAmount();
        }
    }

    public String getCurrentStrategyInfo() {
        return discountStrategy.getStrategyDescription();
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }
}