package com.ecommerce.discount.strategies;

import com.ecommerce.discount.DiscountStrategy;
import com.ecommerce.discount.model.Order;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private final double discountRate;

    public PercentageDiscountStrategy(double discountRate) {
        // Maximum 50% discount for safety
        this.discountRate = Math.min(discountRate, 0.5);
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double discountAmount = originalPrice * discountRate;
        return originalPrice - discountAmount;
    }

    @Override
    public String getStrategyDescription() {
        return String.format("Percentage Discount (%.1f%%)", discountRate * 100);
    }

    @Override
    public boolean isEligible(Order order) {
        return order.isHighValueOrder() && order.getCustomer().isPremiumCustomer();
    }

    public double getDiscountRate() {
        return discountRate;
    }
}