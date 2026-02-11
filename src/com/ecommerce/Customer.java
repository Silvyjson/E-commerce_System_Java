package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.orders.Order;

public class Customer {

    private int customerID;
    private String name;
    private List<Product> cart;

    // Constructor
    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.cart = new ArrayList<>();
    }

    // Getters
    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public List<Product> getCart() {
        return cart;
    }

    // Add Product to Cart
    public void addToCart(Product product) {
        cart.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    // Remove Product from Cart
    public void removeFromCart(Product product) {
        if (cart.remove(product)) {
            System.out.println(product.getName() + " removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    // Calculate Total Cost
    public double calculateTotal() {
        double total = 0;
        for (Product p : cart) {
            total += p.getPrice();
        }
        return total;
    }

    // Place Order
    public Order placeOrder(int orderID) throws Exception {
        if (cart.isEmpty()) {
            throw new Exception("Cart is empty. Cannot place an order.");
        }

        Order order = new Order(orderID, this, cart);
        cart.clear(); // Empty cart after ordering
        return order;
    }

    // Display Customer Info
    public void displayCustomer() {
        System.out.println("Customer: " + name + " (ID: " + customerID + ")");
    }
}
