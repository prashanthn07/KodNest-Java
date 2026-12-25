package track.projects;

public class ShoppingCart {
    private String productName;
    private double price;
    private int quantity;

    // Constructor 1: Product name and price (default quantity = 1)
    public ShoppingCart(String productName, double price) {
        this(productName, price, 1);
    }

    // Constructor 2: Product name, price, and quantity
    public ShoppingCart(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Overloaded method 1: Total for this item
    public double calculateTotal() {
        return price * quantity;
    }

    // Overloaded method 2: Subtotal with discount percentage
    public double calculateTotal(double subtotal, double discountPercent) {
        double discount = subtotal * (discountPercent / 100.0);
        return subtotal - discount;
    }

    // Overloaded method 3: Subtotal with discount percentage and tax (GST)
    public double calculateTotal(double subtotal, double discountPercent, double taxPercent) {
        double discounted = calculateTotal(subtotal, discountPercent);
        double tax = discounted * (taxPercent / 100.0);
        return discounted + tax;
    }

    // Display item details
    public void displayItem() {
        System.out.println(productName + " | Price: ₹" + price +
                " | Qty: " + quantity + " | Item Total: ₹" + calculateTotal());
    }
    public static void main(String[] args) {
        // Creating multiple objects using constructors
        ShoppingCart item1 = new ShoppingCart("Shoes", 2500.0); // uses qty = 1
        ShoppingCart item2 = new ShoppingCart("T-Shirt", 800.0, 2);
        ShoppingCart item3 = new ShoppingCart("Backpack", 1500.0, 1);

        System.out.println("=== Shopping Cart Items ===");
        item1.displayItem();
        item2.displayItem();
        item3.displayItem();

        double subtotal = item1.calculateTotal() + item2.calculateTotal() + item3.calculateTotal();
        double afterDiscount = item1.calculateTotal(subtotal, 10.0);
        double finalBill = item1.calculateTotal(subtotal, 10.0, 18.0);

        System.out.println("---------------------------------------");
        System.out.println("Subtotal                       : ₹" + subtotal);
        System.out.println("After 10% Discount             : ₹" + afterDiscount);
        System.out.println("Final Bill (10% off + 18% GST) : ₹" + finalBill);
    }
}
