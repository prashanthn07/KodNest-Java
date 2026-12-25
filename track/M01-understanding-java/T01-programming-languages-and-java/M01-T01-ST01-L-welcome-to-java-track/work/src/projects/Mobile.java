package Projects;

public class Mobile {
    String brand;
    String model;
    double price;

    Mobile(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung", "S24", 50000);
        Mobile m2 = new Mobile("Apple", "iPhone 15", 70000);

        m1.display();
        System.out.println();
        m2.display();
    }
}
