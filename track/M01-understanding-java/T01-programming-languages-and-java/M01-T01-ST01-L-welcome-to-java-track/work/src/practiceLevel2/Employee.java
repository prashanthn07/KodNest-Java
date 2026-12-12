package practiceLevel2;

public class Employee {
    String name;
    double salary;
    
    void updateSalary(double Salary) {
        this.salary = Salary;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Update Salary: " + salary);
    }

    public static void main(String[] args) {
     Employee e1 = new Employee();
     e1.name = "Prashu";
     e1.salary = 20000;
     
     e1.updateSalary(50000);
     e1.displayEmployeeDetails();
    }
    
}
