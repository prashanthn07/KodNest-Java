package Conditions;
public class pgm1 {
    public static void main(String[] args) {
        // Declared the Hard Core Values
        String customerName = "Rahul";
        int unitsConsumed = 350;

        double electricityBill = 0;
        double surgeCharge = 0;
        double totalBill = 0;

        // check vaild units and calculate the bill
        if(unitsConsumed <= 0) {
            System.out.println("Invalid units");
        }
        else if(unitsConsumed <= 100) {
            electricityBill = unitsConsumed * 2;
        }
        else if(unitsConsumed <= 200) {
            electricityBill = unitsConsumed * 3;
        }
        else if(unitsConsumed <= 300) {
            electricityBill = unitsConsumed * 5;
        }
        else {
            electricityBill = unitsConsumed * 7;
        }

        // surgeChange calculation
        if(unitsConsumed <= 0) {
            if(electricityBill > 1000) {
                surgeCharge = electricityBill * 0.05;
            }
            else {
                surgeCharge = 0;
            }
            totalBill = electricityBill + surgeCharge;

            // Display Details
            System.out.println("Customer Name: " + customerName);
            System.out.println("Units Consumed: " + unitsConsumed);
            System.out.println("Electricity Bill: " + electricityBill);
            System.out.println("Surge Charge: " + surgeCharge);
            System.out.println("Total Bill: " + totalBill);
        }
    }
}