package track.projects;

public class Employee {
    int employeeId;
    String name;
    double salary;

    public Employee(int employeeId) {
        this.employeeId = employeeId;
        this.name = "Unknown";
        this.salary = 0.0;
    }

    public Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = 0.0;
    }

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void displayDetails() {
        System.out.println("Employee ID    : " + employeeId);
        System.out.println("Name           : " + name);
        System.out.println("Monthly Salary : " + salary);
        System.out.println("Annual Salary  : " + calculateAnnualSalary());
        System.out.println("------------------------------");
    }

    public static void main(String[] args) {
        // Creating three Employee objects using constructor overloading
        Employee e1 = new Employee(101);
        Employee e2 = new Employee(102, "Rohan");
        Employee e3 = new Employee(103, "Priya", 45000.0);

        // Displaying details for all three employees
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
    }
    
}
