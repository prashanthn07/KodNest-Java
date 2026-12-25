package Projects;

public class Car {
    String brand;
    String model;
    double price;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyota", "Innova", 2000000);
        Car c2 = new Car("Tata", "Nexon", 1200000);

        c1.display();
        c2.display();
    }
}
