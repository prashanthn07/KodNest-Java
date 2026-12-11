package practice;

public class student {
    String name;
    int rollNumber;
    int age;

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "Prashu";
        s1.rollNumber = 101;
        s1.age = 20;

        s1.displayDetails();

    }
}
