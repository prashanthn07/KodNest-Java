package Projects;

public class ShoppingCart {
    String productName;
    double price;
    int quantity;

    ShoppingCart(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotal() {
        return price * quantity;
    }

    void display() {
        System.out.println("Product: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: " + calculateTotal());
    }

    public static void main(String[] args) {
        ShoppingCart s1 = new ShoppingCart("Laptop", 50000, 1);
        ShoppingCart s2 = new ShoppingCart("Mobile", 20000, 2);

        s1.display();
        System.out.println();
        s2.display();
    }
}
