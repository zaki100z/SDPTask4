package com.ecommerce.discount.strategies;

import com.ecommerce.discount.DiscountStrategy;
import com.ecommerce.discount.model.Order;

public class SeasonalDiscountStrategy implements DiscountStrategy {
    private final String season;

    public SeasonalDiscountStrategy(String season) {
        this.season = season;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        double discountRate = getSeasonalDiscountRate();
        return originalPrice * (1 - discountRate);
    }

    @Override
    public String getStrategyDescription() {
        return String.format("Seasonal %s Discount", season);
    }

    @Override
    public boolean isEligible(Order order) {
        return isCurrentSeason() && order.getTotalAmount() > 50.0;
    }

    private double getSeasonalDiscountRate() {
        switch (season.toLowerCase()) {
            case "christmas": return 0.15;
            case "black friday": return 0.25;
            case "summer": return 0.10;
            default: return 0.05;
        }
    }

    private boolean isCurrentSeason() {
        // Simplified - in real app, check actual dates
        return true;
    }

    public String getSeason() {
        return season;
    }
}