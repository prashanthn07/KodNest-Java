package Loops;
public class pgm19 {
    public static void main(String[] args) {
        for(int i=1; i<=5; i++) {
            for(int k=1; k<=5-i+1; k++) {
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {
                // System.out.print("* ");
                System.out.print(j +" ");
            }
            System.out.println();
        }
        for(int i=1; i<=5; i++) {
            for(int k=1; k<=i; k++) {
                System.out.print(" ");
            }
            for(int j=1; j<=5-i+1; j++) {
                // System.out.print("* ");
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
    
}
