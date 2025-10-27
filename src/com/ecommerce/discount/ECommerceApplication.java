package com.ecommerce.discount;

import com.ecommerce.discount.factory.DiscountStrategyFactory;
import com.ecommerce.discount.model.Customer;
import com.ecommerce.discount.model.CustomerTier;
import com.ecommerce.discount.model.Order;
import com.ecommerce.discount.strategies.*;

public class ECommerceApplication {
    public static void main(String[] args) {
        System.out.println("🏪 E-Commerce Discount System Started\n");

        // Create customers with different tiers
        Customer regularCustomer = new Customer("C001", "John Doe", CustomerTier.REGULAR, 500);
        Customer premiumCustomer = new Customer("C002", "Jane Smith", CustomerTier.PREMIUM, 1500);
        Customer vipCustomer = new Customer("C003", "Bob Wilson", CustomerTier.VIP, 2000);
        Customer firstTimeCustomer = new Customer("C004", "Alice Brown", CustomerTier.REGULAR, 0);

        // Create different types of orders
        Order smallOrder = new Order("O001", 75.0, 2, regularCustomer, false);
        Order largeOrder = new Order("O002", 250.0, 8, premiumCustomer, false);
        Order firstOrder = new Order("O003", 100.0, 3, firstTimeCustomer, true);
        Order weekendOrder = new Order("O004", 150.0, 4, vipCustomer, false);

        // Initialize discount calculator
        DiscountCalculator discountCalculator = new DiscountCalculator(
                new PercentageDiscountStrategy(0.1)
        );

        // Test different scenarios
        testScenario(discountCalculator, smallOrder, "Regular Customer - Small Order");
        testScenario(discountCalculator, largeOrder, "Premium Customer - Large Order");
        testScenario(discountCalculator, firstOrder, "First-Time Customer");
        testScenario(discountCalculator, weekendOrder, "VIP Customer - Weekend Order");

        // Demonstrate strategy switching
        demonstrateStrategySwitching();

        // Demonstrate factory usage
        demonstrateFactoryUsage();
    }

    private static void testScenario(DiscountCalculator calculator, Order order, String scenarioName) {
        System.out.println("=" .repeat(50));
        System.out.println("📋 Scenario: " + scenarioName);
        System.out.println("📦 " + order);
        System.out.println("💰 Original Price: $" + order.getTotalAmount());
        System.out.println("🎯 Strategy: " + calculator.getCurrentStrategyInfo());

        double finalPrice = calculator.calculateFinalPrice(order);
        System.out.println("💳 Final Price: $" + finalPrice);

        if (finalPrice < order.getTotalAmount()) {
            double saved = order.getTotalAmount() - finalPrice;
            System.out.println("🎉 You saved: $" + saved);
        }
        System.out.println();
    }

    private static void demonstrateStrategySwitching() {
        System.out.println("=" .repeat(50));
        System.out.println("🔄 DEMONSTRATING RUNTIME STRATEGY SWITCHING");
        System.out.println("=" .repeat(50));

        Customer customer = new Customer("C005", "Charlie Davis", CustomerTier.PREMIUM, 1200);
        Order order = new Order("O005", 200.0, 6, customer, false);

        DiscountCalculator calculator = new DiscountCalculator(
                new PercentageDiscountStrategy(0.1)
        );

        // Test multiple strategies on same order
        DiscountStrategy[] strategies = {
                new PercentageDiscountStrategy(0.15),
                new FixedAmountDiscountStrategy(25.0),
                new SeasonalDiscountStrategy("Christmas"),
                new FirstTimeCustomerStrategy()
        };

        for (DiscountStrategy strategy : strategies) {
            calculator.setDiscountStrategy(strategy);
            double finalPrice = calculator.calculateFinalPrice(order);
            System.out.printf("Strategy: %-35s | Final Price: $%.2f%n",
                    strategy.getStrategyDescription(), finalPrice);
        }
    }

    private static void demonstrateFactoryUsage() {
        System.out.println("=" .repeat(50));
        System.out.println("🏭 DEMONSTRATING STRATEGY FACTORY");
        System.out.println("=" .repeat(50));

        Customer customer = new Customer("C006", "Diana Evans", CustomerTier.REGULAR, 800);
        Order order = new Order("O006", 120.0, 7, customer, false);

        // Use factory to create strategies
        DiscountStrategy percentageStrategy = DiscountStrategyFactory.createStrategy("percentage", 0.2);
        DiscountStrategy fixedStrategy = DiscountStrategyFactory.createStrategy("fixed", 30.0);
        DiscountStrategy seasonalStrategy = DiscountStrategyFactory.createStrategy("seasonal", "Summer");

        DiscountCalculator calculator = new DiscountCalculator(percentageStrategy);

        System.out.println("📦 Order: " + order);
        System.out.println("💰 Original Price: $" + order.getTotalAmount());

        // Test factory-created strategies
        DiscountStrategy[] factoryStrategies = {percentageStrategy, fixedStrategy, seasonalStrategy};

        for (DiscountStrategy strategy : factoryStrategies) {
            calculator.setDiscountStrategy(strategy);
            double finalPrice = calculator.calculateFinalPrice(order);
            System.out.printf("Factory Strategy: %-30s | Final Price: $%.2f%n",
                    strategy.getStrategyDescription(), finalPrice);
        }
    }
}