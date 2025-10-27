package com.ecommerce.discount;

import com.ecommerce.discount.model.Order;

public interface DiscountStrategy {
    double applyDiscount(double originalPrice);
    String getStrategyDescription();
    boolean isEligible(Order order);
}