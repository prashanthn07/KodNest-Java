package Constructor;

public class Student {
    String name;
    int age;
    double height;
    void input(String x, int y, double z) {
        name = x;
        age = y;
        height = z;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.input("Prashu", 12, 4.5);
        s1.display();
    }
}
