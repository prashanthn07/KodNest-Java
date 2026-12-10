package methodoverloading;

public class Restaurant {
    private String customerName;

    // 'this' distinguishes the instance variable from the parameter (resolves shadowing)
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
    }

    // Overloaded method 1: One item
    public void calculateBill(int item1) {
        System.out.println("One Item Bill: " + item1);
    }

    // Overloaded method 2: Two items
    public void calculateBill(int item1, int item2) {
        int total = item1 + item2;
        System.out.println("Two Items Bill: " + total);
    }

    // Overloaded method 3: Three items
    public void calculateBill(int item1, int item2, int item3) {
        int total = item1 + item2 + item3;
        System.out.println("Three Items Bill: " + total);
    }
}
