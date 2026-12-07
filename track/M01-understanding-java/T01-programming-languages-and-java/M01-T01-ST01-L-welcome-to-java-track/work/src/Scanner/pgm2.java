package Scanner;
import java.util.Scanner;

public class pgm2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a:");
        int a = scan.nextInt();

        System.out.println("Enter b:");
        int b = scan.nextInt();

        int res = a + b;
        System.out.println("Addition result is: " + res);

        scan.close();
    }
}
