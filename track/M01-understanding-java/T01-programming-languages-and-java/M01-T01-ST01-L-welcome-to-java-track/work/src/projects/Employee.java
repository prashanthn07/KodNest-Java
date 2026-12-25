package Projects;

public class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 15000;
    }

    double annualSalary() {
        return salary * 12;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Annual Salary: " + annualSalary());
        System.out.println();
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Prashanth", 20000);
        Employee e2 = new Employee(102, "Rahul", 25000);
        Employee e3 = new Employee(103, "Kiran");

        e1.display();
        e2.display();
        e3.display();
    }
}
