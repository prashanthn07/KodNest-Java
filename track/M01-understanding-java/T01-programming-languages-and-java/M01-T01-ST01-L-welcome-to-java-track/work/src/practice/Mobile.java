package practice;

public class Mobile {
    String mobileBrand;
    String modelName;
    double price;

    void displayDetails() {
        System.out.println("Mobile Information");
        System.out.println("Mobile Brand: " + mobileBrand);
        System.out.println("Model Name: " + modelName);
        System.out.println("Mobile Price: " + price);
    }

        public static void main(String[] args) {
         Mobile m1 = new Mobile();
         m1.mobileBrand = "Infinix";
         m1.modelName = "10i";
         m1.price = 10000.0;

         m1.displayDetails();
        }
    }

