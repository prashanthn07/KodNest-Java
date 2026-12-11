package practice;

public class Product {
    String productName;
    int productId;
    double quantity;
    double price;

    void calculateTotalPrice() {
       double totalPrice = quantity * price;
       System.out.println("Product Billing");
       System.err.println("Product Name: " + productName);
       System.out.println("Product Id: " + productId);
       System.out.println("Quantity: " + quantity);
       System.out.println("Price: " + price);
       System.out.println("Total Price: " + totalPrice);
    }

    public static void main(String[] args) {
     Product p1 = new Product();
     p1.productName = "Rice";
     p1.productId = 233;
     p1.quantity = 25;
     p1.price = 500;

     p1.calculateTotalPrice();
    }
}
