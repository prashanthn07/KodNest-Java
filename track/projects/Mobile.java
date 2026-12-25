package track.projects;

public class Mobile {
    String brand;
    String model;
    int ram;
    double price;

    public Mobile() {
        this.brand = "Unknown";
        this.model = "Base Model";
        this.ram = 4;
        this.price = 10000.0;
    }

    // Parameterized constructor
    public Mobile(String brand, String model, int ram, double price) {
        this.brand = brand;
        this.model = model;
        this.ram = ram;
        this.price = price;
    }

    // Overloaded display() method 1: Basic info
    public void display() {
        System.out.println("Mobile: " + brand + " " + model + " | Price: ₹" + price);
    }

    // Overloaded display() method 2: Option to include RAM
    public void display(boolean showRam) {
        if (showRam) {
            System.out.println("Mobile: " + brand + " " + model + " | RAM: " + ram + "GB | Price: ₹" + price);
        } else {
            display();
        }
    }

    // Overloaded display() method 3: Custom header/label
    public void display(String label) {
        System.out.println("--- " + label + " ---");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("RAM   : " + ram + "GB");
        System.out.println("Price : ₹" + price);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        // Using default constructor
        Mobile m1 = new Mobile();
        // Using parameterized constructor
        Mobile m2 = new Mobile("Samsung", "Galaxy S24", 8, 74999.0);

        m1.display();
        m1.display(true);

        System.out.println();
        m2.display();
        m2.display("Flagship Details");
    }
}
