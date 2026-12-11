package practiceLevel2;

public class Customer {
    String name;
    String email;
    String phoneNumber;

    void setDetails(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    void displayCustomerDetails() {
        System.out.println("Customer Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
    }

    public static void main(String[] args) {
     Customer c1 = new Customer();
     c1.setDetails("Prashu" , "nprashu113@gmail.com" , "6366645733");

     c1.displayCustomerDetails();
    }
}
