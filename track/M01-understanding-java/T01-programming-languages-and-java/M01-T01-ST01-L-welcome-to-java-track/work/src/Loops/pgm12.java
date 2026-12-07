package Loops;
public class pgm12 {
    public static void main(String[] args) {
        outer: for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 3) {
                    break outer;
                }
                System.out.println(" i : " + i + " j : " + j);
            }
            System.out.println();
        }
        
    }
}
