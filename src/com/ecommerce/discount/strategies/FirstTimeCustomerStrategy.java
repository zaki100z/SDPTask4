package com.ecommerce.discount.strategies;

import com.ecommerce.discount.DiscountStrategy;
import com.ecommerce.discount.model.Order;

public class FirstTimeCustomerStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double originalPrice) {
        // 20% discount for first-time customers
        return originalPrice * 0.8;
    }

    @Override
    public String getStrategyDescription() {
        return "First-Time Customer Discount (20%)";
    }

    @Override
    public boolean isEligible(Order order) {
        return order.isFirstTimeCustomer() && order.getTotalAmount() > 25.0;
    }
}