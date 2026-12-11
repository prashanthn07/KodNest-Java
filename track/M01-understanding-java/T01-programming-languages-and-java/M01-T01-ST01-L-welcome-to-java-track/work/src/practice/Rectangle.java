package practice;

public class Rectangle {
    int length;
    int breadth;

    void calculateArea() {
     int area = length * breadth;

     System.out.println("Area of Rectangle");
     System.out.println("Length: " + length);
     System.out.println("Breadth: " + breadth);
     System.out.println("Area of Rectangle: " + area);
    }

    public static void main(String[] args) {
     Rectangle r1 = new Rectangle();
     r1.length = 34;
     r1.breadth = 50;

     r1.calculateArea();
    }
    
}
