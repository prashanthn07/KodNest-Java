package track.projects;

import java.util.Scanner;

public class Product {
    int productId;
    String name;
    double price;
    int quantity;

    public Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalCost() {
        return price * quantity;
    }

    void displayDetails() {
        System.out.println("productId: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    public static double calculateBill(double totalAmount) {
        return totalAmount;
    }

    public static double calculateBill(double totalAmount, double discountPercent) {
        double discount = totalAmount * (discountPercent / 100.0);
        return totalAmount - discount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[3];
        double totalCost = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for Product " + (i + 1) + ":");
            System.out.print("Product ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            products[i] = new Product(id, name, price, qty);
            totalCost += products[i].getTotalCost();
            System.out.println();
        }

        System.out.print("Enter discount percentage: ");
        double discountPercent = sc.nextDouble();

        System.out.println("\n=== Product Details ===");
        for (Product p : products) {
            p.displayDetails();
        }

        System.out.println("------------------------");
        System.out.println("Total Bill (without discount): ₹" + Product.calculateBill(totalCost));
        System.out.println("Total Bill (with " + discountPercent + "% discount): ₹" + Product.calculateBill(totalCost, discountPercent));

        sc.close();
    }
}