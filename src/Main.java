
import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.orders.Order;

public class Main {

    public static void main(String[] args) {

        // Create Products
        Product p1 = new Product(101, "Laptop", 850.00);
        Product p2 = new Product(102, "Headphones", 120.00);
        Product p3 = new Product(103, "Smartphone", 600.00);

        // Browse Products
        System.out.println("Available Products:");
        p1.displayProduct();
        p2.displayProduct();
        p3.displayProduct();

        // Create Customer
        Customer customer = new Customer(1, "Silvia");

        customer.displayCustomer();

        // Add Products to Cart
        customer.addToCart(p1);
        customer.addToCart(p2);

        // Display Total
        System.out.println("\nCart Total: $" + customer.calculateTotal());

        // Place Order
        try {
            Order order = customer.placeOrder(5001);
            order.generateSummary();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
