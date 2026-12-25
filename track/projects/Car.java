package track.projects;

public class Car {
    private String brand;
    private String model;
    private double price;
    private int manufacturingYear;

    public Car(String brand, String model, double price) {
        this(brand, model, price, 2026);
    }

    public Car(String brand, String model, double price, int manufacturingYear) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.manufacturingYear = manufacturingYear;
    }

    public double priceAfterDiscount(double discountPercent) {
        return price - (price * discountPercent / 100.0);
    }

    public void displayDetails() {
        System.out.println("Brand             : " + brand);
        System.out.println("Model             : " + model);
        System.out.println("Manufacturing Year: " + manufacturingYear);
        System.out.println("Original Price    : " + price);
    }

    public static void main(String[] args) {
        
        Car car1 = new Car("Hyundai", "i20", 850000.0);
        Car car2 = new Car("Tata", "Nexon", 1150000.0, 2025);

        car1.displayDetails();
        System.out.println("Discounted Price  : " + car1.priceAfterDiscount(10.0));
        System.out.println("----------------------------------");

        car2.displayDetails();
        System.out.println("Discounted Price  : " + car2.priceAfterDiscount(8.0));
        System.out.println("----------------------------------");
    }
}

