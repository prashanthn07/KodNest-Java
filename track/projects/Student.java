package track.projects;

public class Student {
    String name;
    int rollNumber;
    double mark1, mark2, mark3;

    public Student(String name, int rollNumber, double mark1, double mark2, double mark3) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public double calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNumber
                + ", Total: " + calculateTotal() + ", Average: " + calculateAverage());
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aarav", 101, 85, 90, 88);
        Student s2 = new Student("Diya", 102, 78, 82, 80); 
        
        s1.displayDetails();
        s2.displayDetails();     
    }
}



