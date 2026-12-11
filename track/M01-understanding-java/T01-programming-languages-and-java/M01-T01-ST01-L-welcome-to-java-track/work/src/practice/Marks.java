package practice;

public class Marks {
    String studentName;
    int marks1;
    int marks2;
    int marks3;

    void calculateTotalMarks() {
     int totalMarks = marks1 + marks2 + marks3;
     double averageMarks= totalMarks / 3;
     System.out.println("Total Marks");
     System.out.println("Student Name: " + studentName);
     System.out.println("Marks: " + marks1);
     System.out.println("Marks: " + marks2);
     System.out.println("Marks: " + marks3);
     System.out.println("Total Marks: " + totalMarks);
     System.out.println("Average Marks: " + averageMarks);
    }

    public static void main(String[] args) {
     Marks m1 = new Marks();
     m1.studentName = "Prashu";
     m1.marks1 = 67;
     m1.marks2 = 78;
     m1.marks3 = 56;

     m1.calculateTotalMarks();
    }
}
