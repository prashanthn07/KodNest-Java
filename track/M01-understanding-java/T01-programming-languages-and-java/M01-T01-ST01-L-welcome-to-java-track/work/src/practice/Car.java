package practice;

public class Car {
    String brand;
    String model;
    String color;
    int price;

    void displayCarDetails() {
        System.out.println("Car Information");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("price: " + price);
    }

    public static void main(String[] args) {
     Car c1 = new Car();
     c1.brand = "TATA";
     c1.model = "Punch";
     c1.color = "Black";
     c1.price = 3000000;

     c1.displayCarDetails();

    }
}
