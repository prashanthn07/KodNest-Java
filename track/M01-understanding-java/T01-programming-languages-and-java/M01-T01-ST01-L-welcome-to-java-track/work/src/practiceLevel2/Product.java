package practiceLevel2;

public class Product {
    String productName;
    double price;

    void setProductNameDetails(String productName, double Price) {
        this.productName = productName;
        this.price = Price;
    }

    void displayProductNameDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
     Product p1 = new Product();
     p1.productName = "phone";
     p1.price = 20000;

     p1.displayProductNameDetails();
    }
    
}
