package methodoverloading;

import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();
        int price1 = scanner.nextInt();
        int price2 = scanner.nextInt();
        int price3 = scanner.nextInt();

        Restaurant restaurant = new Restaurant();
        restaurant.setCustomerName(name);
        restaurant.displayCustomer();

        restaurant.calculateBill(price1);
        restaurant.calculateBill(price1, price2);
        restaurant.calculateBill(price1, price2, price3);

        scanner.close();
    }
}
