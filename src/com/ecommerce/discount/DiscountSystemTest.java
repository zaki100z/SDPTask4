package com.ecommerce.discount;

import com.ecommerce.discount.model.Customer;
import com.ecommerce.discount.model.CustomerTier;
import com.ecommerce.discount.model.Order;
import com.ecommerce.discount.strategies.*;

public class DiscountSystemTest {
    public static void main(String[] args) {
        testPercentageDiscount();
        testFixedAmountDiscount();
        testFirstTimeCustomerDiscount();
        System.out.println("✅ All tests completed!");
    }

    private static void testPercentageDiscount() {
        Customer premiumCustomer = new Customer("T001", "Test Premium", CustomerTier.PREMIUM, 1500);
        Order highValueOrder = new Order("T001", 150.0, 3, premiumCustomer, false);

        DiscountCalculator calculator = new DiscountCalculator(new PercentageDiscountStrategy(0.15));
        double result = calculator.calculateFinalPrice(highValueOrder);

        assert result == 127.5 : "Percentage discount calculation failed";
        System.out.println("✅ Percentage discount test passed");
    }

    private static void testFixedAmountDiscount() {
        Customer highLoyaltyCustomer = new Customer("T002", "Test Loyal", CustomerTier.REGULAR, 1500);
        Order bulkOrder = new Order("T002", 100.0, 6, highLoyaltyCustomer, false);

        DiscountCalculator calculator = new DiscountCalculator(new FixedAmountDiscountStrategy(20.0));
        double result = calculator.calculateFinalPrice(bulkOrder);

        assert result == 80.0 : "Fixed amount discount calculation failed";
        System.out.println("✅ Fixed amount discount test passed");
    }

    private static void testFirstTimeCustomerDiscount() {
        Customer firstTimeCustomer = new Customer("T003", "Test New", CustomerTier.REGULAR, 0);
        Order qualifiedOrder = new Order("T003", 50.0, 2, firstTimeCustomer, true);

        DiscountCalculator calculator = new DiscountCalculator(new FirstTimeCustomerStrategy());
        double result = calculator.calculateFinalPrice(qualifiedOrder);

        assert result == 40.0 : "First-time customer discount calculation failed";
        System.out.println("✅ First-time customer discount test passed");
    }
}