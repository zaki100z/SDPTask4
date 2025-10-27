package com.ecommerce.discount.model;

public class Customer {
    private final String customerId;
    private final String name;
    private final CustomerTier tier;
    private final int loyaltyPoints;

    public Customer(String customerId, String name, CustomerTier tier, int loyaltyPoints) {
        this.customerId = customerId;
        this.name = name;
        this.tier = tier;
        this.loyaltyPoints = loyaltyPoints;
    }

    public boolean isPremiumCustomer() {
        return tier == CustomerTier.PREMIUM;
    }

    public boolean isVIPCustomer() {
        return tier == CustomerTier.VIP;
    }

    public boolean hasHighLoyaltyPoints() {
        return loyaltyPoints > 1000;
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public CustomerTier getTier() { return tier; }
    public int getLoyaltyPoints() { return loyaltyPoints; }

    @Override
    public String toString() {
        return String.format("Customer{id='%s', name='%s', tier=%s, points=%d}",
                customerId, name, tier, loyaltyPoints);
    }
}