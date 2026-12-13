package practiceLevel2;

public class Student {
    String name;
    int age;
    String collegeName;

    void setStudentDetails(String name, int age, String collegeName) {
        this.name = name;
        this.age = age;
        this.collegeName = collegeName;
    }

    void displayStudentDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College Name: " + collegeName);
    }

    public static void main(String[] args) {
     Student s1 = new Student();
     s1.name = "prashu";
     s1.age = 17;
     s1.collegeName = "SMJ pu College";

     s1.displayStudentDetails();
    }
}
