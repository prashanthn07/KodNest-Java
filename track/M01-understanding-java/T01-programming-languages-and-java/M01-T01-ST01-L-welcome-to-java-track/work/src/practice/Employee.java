package practice;

public class Employee {
    int employeeId;
    String name;
    double monthlySalary;

    void calculateAnnualSalary() {
       double annualSalary = monthlySalary * 12;

       System.out.println("Employee Details");
       System.out.println("Employee Id: " + employeeId);
       System.out.println("Employee Name: " + name);
       System.out.println("Monthly Salary: " + monthlySalary);
       System.out.println("Annual Salary: " + annualSalary);
    }

    public static void main(String[] args) {
      Employee s1 = new Employee();

      s1.employeeId = 101;
      s1.name = "Prashu";
      s1.monthlySalary = 25000.0;

      s1.calculateAnnualSalary();
    }
    
}
