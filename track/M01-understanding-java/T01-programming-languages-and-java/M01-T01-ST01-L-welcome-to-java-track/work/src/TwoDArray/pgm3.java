package TwoDArray;
import java.util.Scanner;
public class pgm3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter Array Elements :");
        for (int i=0; i<=a.length-1; i++) {
            a[i] = scan.nextInt();
        }
        int rev[] = new int[5];
        int j=rev.length-1;
        for (int i=0; i<=a.length-1; i++) {
            
            rev[j] = a[i];
            j--;
        }
        System.out.println("Original Array IS :");
        for (int i=0; i<=a.length-1; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("Reversed Array Is :");

        for (int i=0; i<=rev.length-1; i++) {
            System.out.print(rev[i] + " ");
        }
        scan.close();
    }
    
}
