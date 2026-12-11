package practice;

public class Electricity {
    String customerName;
    int meterNumber;
    int unitsConsumed;

    void calculateTotalBill() {
     double totalBill = unitsConsumed * 7;

     System.out.println("Electricity Bill");
     System.out.println("Customer Name: " + customerName);
     System.out.println("Meter Number: " + meterNumber);
     System.out.println("Units Consumed: " + unitsConsumed);
     System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
     Electricity e1 = new Electricity();
     e1.customerName = "Prashu";
     e1.meterNumber = 101;
     e1.unitsConsumed = 40;

     e1.calculateTotalBill();
    }
    
}
