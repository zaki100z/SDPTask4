package com.ecommerce.discount.strategies;

import com.ecommerce.discount.DiscountStrategy;
import com.ecommerce.discount.model.Order;

public class FixedAmountDiscountStrategy implements DiscountStrategy {
    private final double discountAmount;

    public FixedAmountDiscountStrategy(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        // Prevent negative prices
        return Math.max(originalPrice - discountAmount, 0.0);
    }

    @Override
    public String getStrategyDescription() {
        return String.format("Fixed Amount Discount ($%.2f)", discountAmount);
    }

    @Override
    public boolean isEligible(Order order) {
        return order.isBulkOrder() || order.getCustomer().hasHighLoyaltyPoints();
    }

    public double getDiscountAmount() {
        return discountAmount;
    }
}