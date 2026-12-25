package Projects;

public class Student {
    String name;
    int rollNo;
    int m1, m2, m3;

    Student(String name, int rollNo, int m1, int m2, int m3) {
        this.name = name;
        this.rollNo = rollNo;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    int total() {
        return m1 + m2 + m3;
    }

    double average() {
        return total() / 3.0;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total: " + total());
        System.out.println("Average: " + average());
    }

    public static void main(String[] args) {
        Student s1 = new Student("Prashanth", 1, 80, 90, 85);
        Student s2 = new Student("Rahul", 2, 70, 75, 80);

        s1.display();
        System.out.println();

        s2.display();
    }
}
