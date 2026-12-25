package track.projects;

public class Patient {
    private int patientId;
    private String patientName;
    private int age;
    private double consultationFee;

    // Constructor 1: ID and Name only
    public Patient(int patientId, String patientName) {
        this(patientId, patientName, 0, 500.0);
    }

    // Constructor 2: ID, Name, and Age
    public Patient(int patientId, String patientName, int age) {
        this(patientId, patientName, age, 500.0);
    }

    // Constructor 3: All details
    public Patient(int patientId, String patientName, int age, double consultationFee) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.consultationFee = consultationFee;
    }

    // Method to calculate hospital bill (consultation + room charges + medicine cost)
    public double calculateBill(int days, double roomChargePerDay, double medicineCost) {
        return consultationFee + (days * roomChargePerDay) + medicineCost;
    }

    // Method to display patient details
    public void displayDetails() {
        System.out.println("Patient ID       : " + patientId);
        System.out.println("Patient Name     : " + patientName);
        System.out.println("Age              : " + (age > 0 ? age : "Not specified"));
        System.out.println("Consultation Fee : ₹" + consultationFee);
    }
    public static void main(String[] args) {
        Patient p1 = new Patient(101, "Kiran");
        Patient p2 = new Patient(102, "Divya", 29);
        Patient p3 = new Patient(103, "Suresh", 54, 800.0);

        p1.displayDetails();
        System.out.println("Total Bill       : ₹" + p1.calculateBill(0, 0, 300.0));
        System.out.println("-----------------------------");

        p2.displayDetails();
        System.out.println("Total Bill       : ₹" + p2.calculateBill(2, 1500.0, 600.0));
        System.out.println("-----------------------------");

        p3.displayDetails();
        System.out.println("Total Bill       : ₹" + p3.calculateBill(3, 2000.0, 1200.0));
        System.out.println("-----------------------------");
    }  
}
