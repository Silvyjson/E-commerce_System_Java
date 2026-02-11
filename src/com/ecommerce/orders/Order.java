package com.ecommerce.orders;

import java.util.List;

import com.ecommerce.Customer;
import com.ecommerce.Product;

public class Order {

    private int orderID;
    private Customer customer;
    private List<Product> products;
    private double total;
    private String status;

    // Constructor
    public Order(int orderID, Customer customer, List<Product> products) {
        this.orderID = orderID;
        this.customer = customer;
        this.products = products;
        this.total = calculateOrderTotal();
        this.status = "Placed";
    }

    // Calculate Total
    private double calculateOrderTotal() {
        double sum = 0;
        for (Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }

    // Update Status
    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    // Order Summary
    public void generateSummary() {
        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer.getName());

        System.out.println("\nProducts Ordered:");
        for (Product p : products) {
            System.out.println("- " + p.getName() + " ($" + p.getPrice() + ")");
        }

        System.out.println("\nTotal Cost: $" + total);
        System.out.println("Order Status: " + status);
        System.out.println("=========================");
    }
}
