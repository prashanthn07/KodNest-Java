package Array;

import java.util.Scanner;

public class pgm2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter Array Elements :");
        for(int i=0; i<=a.length-1; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("Array Elements are :");
        for(int i=0; i<=a.length-1; i++) {
            System.out.println(a[i]);
        }
        int sum = 0;
        for(int i=0; i<=a.length-1; i++) {
            sum = sum + a[i];
        }
        System.out.println("Sum of Array is :" + sum);

        scan.close();
    }
}
