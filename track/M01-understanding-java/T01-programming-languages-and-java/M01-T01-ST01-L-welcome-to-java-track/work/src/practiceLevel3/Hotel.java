package practiceLevel3;

public class Hotel {
    String customerName;
    int roomNumber;
    int numberOfDays;
    int pricePerDay;

    void setDetails(String customerName, int roomNumber, int numberOfDays, int pricePerDay) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = pricePerDay;
    }

    public  int calculateBill() {
        return  numberOfDays * pricePerDay;
    }

    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Number Of Days: " + numberOfDays);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Total Bill: " + calculateBill());
    }

    public static void main(String[] args) {
     Hotel h1 = new Hotel();
     h1.customerName = "Prashu";
     h1.roomNumber = 106;
     h1.numberOfDays = 5;
     h1.pricePerDay = 1000;

     h1.displayDetails();
    }
    
}
