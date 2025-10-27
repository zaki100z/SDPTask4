package com.ecommerce.discount.model;

import java.time.LocalDate;
import java.time.DayOfWeek;

public class Order {
    private final String orderId;
    private final double totalAmount;
    private final int itemCount;
    private final Customer customer;
    private final boolean isFirstTimeCustomer;
    private final LocalDate orderDate;

    public Order(String orderId, double totalAmount, int itemCount,
                 Customer customer, boolean isFirstTimeCustomer) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.itemCount = itemCount;
        this.customer = customer;
        this.isFirstTimeCustomer = isFirstTimeCustomer;
        this.orderDate = LocalDate.now();
    }

    // Clean, focused methods
    public boolean isHighValueOrder() {
        return totalAmount > 100.0;
    }

    public boolean isBulkOrder() {
        return itemCount > 5;
    }

    public boolean isWeekendOrder() {
        DayOfWeek day = orderDate.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    // Getters
    public String getOrderId() { return orderId; }
    public double getTotalAmount() { return totalAmount; }
    public int getItemCount() { return itemCount; }
    public Customer getCustomer() { return customer; }
    public boolean isFirstTimeCustomer() { return isFirstTimeCustomer; }
    public LocalDate getOrderDate() { return orderDate; }

    @Override
    public String toString() {
        return String.format("Order{id='%s', amount=%.2f, items=%d, customer=%s}",
                orderId, totalAmount, itemCount, customer.getName());
    }
}