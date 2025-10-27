package com.ecommerce.discount.factory;

import com.ecommerce.discount.DiscountStrategy;
import com.ecommerce.discount.strategies.*;

public class DiscountStrategyFactory {
    public static DiscountStrategy createStrategy(String strategyType, Object... parameters) {
        switch (strategyType.toLowerCase()) {
            case "percentage":
                double rate = parameters.length > 0 ? (Double) parameters[0] : 0.1;
                return new PercentageDiscountStrategy(rate);

            case "fixed":
                double amount = parameters.length > 0 ? (Double) parameters[0] : 10.0;
                return new FixedAmountDiscountStrategy(amount);

            case "seasonal":
                String season = parameters.length > 0 ? (String) parameters[0] : "General";
                return new SeasonalDiscountStrategy(season);

            case "firsttime":
                return new FirstTimeCustomerStrategy();

            default:
                throw new IllegalArgumentException("Unknown discount strategy: " + strategyType);
        }
    }
}